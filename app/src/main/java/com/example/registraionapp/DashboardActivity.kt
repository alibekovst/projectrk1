package com.example.registraionapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val btnGoProfile = findViewById<Button>(R.id.btnGoProfile)
        val btnLogout = findViewById<Button>(R.id.btnLogout)
        val btnCalorie = findViewById<Button>(R.id.btnCalorie)

        val email = intent.getStringExtra("EMAIL")

        // Переход на калькулятор
        btnCalorie.setOnClickListener {
            val intent = Intent(this, CalorieActivity::class.java)
            startActivity(intent)
        }

        // Переход на профиль
        btnGoProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("EMAIL", email)
            startActivity(intent)
        }

        // Выйти из аккаунта
        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }
}