/**
 * Course: F2025 MAD204-01 Java Development for Mobile Apps
 * Lab 2: Login + Greeting App
 * Author: Nithin Amin (A00194432)
 * Date: October 2025
 * Description: MainActivity displays the login screen. The user enters a name and
 * clicks Login to navigate to the Greeting screen via Intent.
 */


package com.example.lab2loginapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameInput: EditText = findViewById(R.id.editTextName)
        val loginButton: Button = findViewById(R.id.buttonLogin)

        loginButton.setOnClickListener {
            val name = nameInput.text.toString().trim()
            if (name.isNotEmpty()) {
                val intent = Intent(this, SecondActivity::class.java)
                intent.putExtra("USERNAME", name)
                startActivity(intent)
            } else {
                nameInput.error = "Please enter your name"
                nameInput.requestFocus()
            }
        }
    }
}