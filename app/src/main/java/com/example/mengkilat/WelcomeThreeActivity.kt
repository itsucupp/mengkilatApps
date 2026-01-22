package com.example.mengkilat

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class WelcomeThreeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome_three)

        val btnNext = findViewById<Button>(R.id.btnNext)
        val btnBack = findViewById<ImageView>(R.id.btnBack)

        btnNext.setOnClickListener {
            val intent = Intent(this, AuthSelectionActivity::class.java)
            startActivity(intent)
            finish()
        }


        btnBack.setOnClickListener {
            finish() // Kembali ke halaman kedua
        }
    }
}
