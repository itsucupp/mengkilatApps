package com.example.mengkilat

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AuthSelectionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_auth_selection)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnLogin.setOnClickListener {
            // Jika nanti sudah buat LoginActivity, buka tanda // di bawah ini:
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

        btnRegister.setOnClickListener {
            // Jika nanti sudah buat RegisterActivity, buka tanda // di bawah ini:
             val intent = Intent(this, RegisterActivity::class.java)
             startActivity(intent)
        }
    }
}
