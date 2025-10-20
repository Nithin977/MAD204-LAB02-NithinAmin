/**
 * Course: F2025 MAD204-01 Java Development for Mobile Apps
 * Lab 2: Login + Greeting App
 * Author: Nithin Amin (A00194432)
 * Date: October 2025
 * Description: SecondActivity displays a personalized welcome message and provides
 * a Logout button that returns to the login screen.
 */
package com.example.lab2loginapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.second_activity)

        val name = intent.getStringExtra("USERNAME") ?: "User"
        val greetingText: TextView = findViewById(R.id.textViewGreeting)
        val logoutButton: Button = findViewById(R.id.buttonLogout)

        greetingText.text = "Welcome, $name!"

        logoutButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish()
        }
    }
}