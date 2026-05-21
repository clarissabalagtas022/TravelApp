package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SignupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = getColor(R.color.dark_brown)
        setContentView(R.layout.activity_signup)

        findViewById<Button>(R.id.signupButton).setOnClickListener {
            UserManager.setLoggedIn(this, true)
            startActivity(Intent(this, MainActivity::class.java))
            finishAffinity()
        }
    }
}