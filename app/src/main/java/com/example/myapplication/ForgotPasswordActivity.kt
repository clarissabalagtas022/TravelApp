package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ForgotPasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = getColor(R.color.dark_brown)
        setContentView(R.layout.activity_forgot_password)

        findViewById<Button>(R.id.resetButton).setOnClickListener {
            Toast.makeText(this, "Reset link sent!", Toast.LENGTH_SHORT).show()
            finish()
        }

        findViewById<TextView>(R.id.backToLogin).setOnClickListener {
            finish()
        }
    }
}