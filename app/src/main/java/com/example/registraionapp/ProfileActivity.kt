package com.example.registraionapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val tvProfileEmail = findViewById<TextView>(R.id.tvProfileEmail)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        val email = intent.getStringExtra("EMAIL")
        tvProfileEmail.text = email ?: "email@example.com"

        // Просто закрываем профиль и возвращаемся на Dashboard
        btnLogout.setOnClickListener {
            finish()
        }
    }
}