package com.example.myapplication

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.Toast
import java.util.Calendar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.View
import androidx.appcompat.widget.PopupMenu
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import com.google.android.material.imageview.ShapeableImageView
import com.google.firebase.database.FirebaseDatabase
import com.google.android.material.chip.ChipGroup
import com.google.android.material.chip.Chip

class NewTripActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_new_trip)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.topBar)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(v.paddingLeft, systemBars.top, v.paddingRight, v.paddingBottom)
            insets
        }




        setupStatusSpinner()
        setupLocationSpinner()
        setupClickListeners()
        setupBottomNav()
        updateTopBar()
    }

    private fun updateTopBar() {
        val btnLogin = findViewById<MaterialButton>(R.id.btnLogin)
        val ivProfile = findViewById<ShapeableImageView>(R.id.ivProfile)

        if (UserManager.isLoggedIn(this)) {
            btnLogin.visibility = View.GONE
            ivProfile.visibility = View.VISIBLE
            ivProfile.setOnClickListener { view ->
                showProfileMenu(view)
            }
        } else {
            btnLogin.visibility = View.VISIBLE
            ivProfile.visibility = View.GONE
            btnLogin.setOnClickListener {
                startActivity(Intent(this, LoginActivity::class.java))
            }
        }
    }

    private fun showProfileMenu(view: View) {
        val popup = PopupMenu(this, view)
        popup.menu.add("Sign out")
        popup.setOnMenuItemClickListener { item ->
            if (item.title == "Sign out") {
                UserManager.setLoggedIn(this, false)
                updateTopBar()
                Toast.makeText(this, "Signed out", Toast.LENGTH_SHORT).show()
                true
            } else false
        }
        popup.show()
    }

    private fun setupLocationSpinner() {
        val spinner = findViewById<Spinner>(R.id.spinnerLocation) ?: return
        val locations = arrayOf(
            "Batanes", "Batangas", "Bohol", "Boracay", "Cebu", 
            "Davao", "Ilocos Norte", "Ilocos Sur", "Laguna", "Manila", 
            "Palawan (El Nido)", "Palawan (Coron)", "Pampanga", "Siargao", "Zambales"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, locations)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    private fun setupStatusSpinner() {
        val spinner = findViewById<Spinner>(R.id.spinnerStatus) ?: return
        val statusOptions = arrayOf("Planning", "In Progress", "Completed")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statusOptions)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    private fun setupClickListeners() {
        val loadingOverlay = findViewById<FrameLayout>(R.id.loadingOverlay)

        findViewById<LinearLayout>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<MaterialButton>(R.id.btnCancel).setOnClickListener {
            finish()
        }

        findViewById<MaterialButton>(R.id.btnCreateTrip).setOnClickListener {
            val tripName = findViewById<EditText>(R.id.etTripName).text.toString()
            val location = findViewById<Spinner>(R.id.spinnerLocation).selectedItem.toString()
            val description = findViewById<EditText>(R.id.etDescription).text.toString()
            val startDate = findViewById<EditText>(R.id.etStartDate).text.toString()
            val endDate = findViewById<EditText>(R.id.etEndDate).text.toString()
            val status = findViewById<Spinner>(R.id.spinnerStatus).selectedItem.toString()
            
            if (tripName.isEmpty()) {
                Toast.makeText(this, "Please enter a trip name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            loadingOverlay.visibility = View.VISIBLE
            
            val database = FirebaseDatabase.getInstance().getReference("trips")
            val tripId = database.push().key
            
            val trip = Trip(
                id = tripId,
                name = tripName,
                location = location,
                description = description,
                startDate = startDate,
                endDate = endDate,
                status = status
            )
            
            if (tripId != null) {
                database.child(tripId).setValue(trip).addOnCompleteListener { task ->
                    loadingOverlay.visibility = View.GONE
                    if (task.isSuccessful) {
                        Toast.makeText(this, "Trip Created Successfully!", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(this, "Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        val etStartDate = findViewById<EditText>(R.id.etStartDate)
        val etEndDate = findViewById<EditText>(R.id.etEndDate)

        etStartDate.setOnClickListener {
            showDatePicker(etStartDate)
        }

        etEndDate.setOnClickListener {
            showDatePicker(etEndDate)
        }
    }

    private fun showDatePicker(editText: EditText) {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            this,
            { _, selectedYear, selectedMonth, selectedDay ->
                val date = "${selectedMonth + 1}/$selectedDay/$selectedYear"
                editText.setText(date)
            },
            year,
            month,
            day
        )
        datePickerDialog.show()
    }

    private fun setupBottomNav() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_trips -> {
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                    true
                }
                R.id.navigation_discover -> {
                    val intent = Intent(this, DiscoverActivity::class.java)
                    startActivity(intent)
                    finish()
                    true
                }
                R.id.navigation_settings -> {
                    val intent = Intent(this, SettingsActivity::class.java)
                    startActivity(intent)
                    finish()
                    true
                }
                else -> false
            }
        }
    }
}
