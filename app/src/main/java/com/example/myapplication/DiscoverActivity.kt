package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton

import android.view.View
import androidx.appcompat.widget.PopupMenu
import com.google.android.material.chip.Chip
import com.google.android.material.imageview.ShapeableImageView

class DiscoverActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_discover)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.topBar)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(v.paddingLeft, systemBars.top, v.paddingRight, v.paddingBottom)
            insets
        }

        setupButtons()
        setupBottomNav()
        setupFilters()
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

    private fun setupFilters() {
        val chipAll = findViewById<Chip>(R.id.chipAll)
        val chipNature = findViewById<Chip>(R.id.chipNature)
        val chipFood = findViewById<Chip>(R.id.chipFood)
        val chipCulture = findViewById<Chip>(R.id.chipCulture)
        val chipRoadside = findViewById<Chip>(R.id.chipRoadside)
        val chipAdventure = findViewById<Chip>(R.id.chipAdventure)

        val chips = listOf(chipAll, chipNature, chipFood, chipCulture, chipRoadside, chipAdventure)

        val cardNature = findViewById<View>(R.id.cardChocolateHills)
        val cardRoadside = findViewById<View>(R.id.cardSanAgustin)
        val cardAdventure = findViewById<View>(R.id.cardMtPulag)
        val cardCulture = findViewById<View>(R.id.cardCalleCrisologo)
        val cardFood = findViewById<View>(R.id.cardZubuchon)
        val cardBanaue = findViewById<View>(R.id.cardBanaue)
        val cardKayangan = findViewById<View>(R.id.cardKayangan)
        val cardFortSantiago = findViewById<View>(R.id.cardFortSantiago)

        val allCards = listOf(cardNature, cardRoadside, cardAdventure, cardCulture, cardFood, cardBanaue, cardKayangan, cardFortSantiago)

        fun updateFilter(selectedChip: Chip) {
            // Update Chip UI
            chips.forEach { chip ->
                if (chip == selectedChip) {
                    chip.setChipBackgroundColorResource(R.color.accent_orange)
                    chip.setTextColor(getColor(R.color.white))
                } else {
                    chip.setChipBackgroundColorResource(R.color.white)
                    chip.setTextColor(getColor(R.color.text_gray))
                }
            }

            // Filter Cards
            allCards.forEach { it.visibility = View.GONE }

            when (selectedChip.id) {
                R.id.chipAll -> allCards.forEach { it.visibility = View.VISIBLE }
                R.id.chipNature -> {
                    cardNature.visibility = View.VISIBLE
                    cardBanaue.visibility = View.VISIBLE
                }
                R.id.chipFood -> cardFood.visibility = View.VISIBLE
                R.id.chipRoadside -> cardRoadside.visibility = View.VISIBLE
                R.id.chipAdventure -> {
                    cardAdventure.visibility = View.VISIBLE
                    cardKayangan.visibility = View.VISIBLE
                }
                R.id.chipCulture -> {
                    cardCulture.visibility = View.VISIBLE
                    cardFortSantiago.visibility = View.VISIBLE
                    cardRoadside.visibility = View.VISIBLE // Reusing San Agustin here as it's also culture/history
                }
            }
        }

        chips.forEach { chip ->
            chip.setOnClickListener { updateFilter(chip) }
        }

        // Initialize with Adventure filter selected as requested
        updateFilter(chipAdventure)
    }

    private fun setupButtons() {
        findViewById<MaterialButton>(R.id.btnNewTripTop).setOnClickListener {
            val intent = Intent(this, NewTripActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupBottomNav() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.navigation_discover
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_trips -> {
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                    true
                }
                R.id.navigation_discover -> true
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
