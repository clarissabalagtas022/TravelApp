package com.example.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.content.Intent
import android.view.View
import android.widget.Toast
import android.widget.TextView
import androidx.appcompat.widget.PopupMenu
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import com.google.android.material.imageview.ShapeableImageView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupButtons()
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

    private fun setupButtons() {
        findViewById<MaterialButton>(R.id.btnNewTrip).setOnClickListener {
            val intent = Intent(this, NewTripActivity::class.java)
            startActivity(intent)
        }

        findViewById<TextView>(R.id.tvSeeAll).setOnClickListener {
            val intent = Intent(this, DiscoverActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupBottomNav() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.navigation_trips
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_trips -> true
                R.id.navigation_discover -> {
                    val intent = Intent(this, DiscoverActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.navigation_settings -> {
                    val intent = Intent(this, SettingsActivity::class.java)
                    startActivity(intent)
                    true
                }
                else -> false
            }
        }
    }
}