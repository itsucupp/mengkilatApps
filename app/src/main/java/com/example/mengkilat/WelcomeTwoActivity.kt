package com.example.mengkilat

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeTwoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome_two)

        val btnNext = findViewById<Button>(R.id.btnNext)
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val tvSkip = findViewById<TextView>(R.id.tvSkip)



        btnBack.setOnClickListener {
            // Kembali ke halaman pertama
            val intent = Intent(this, Welcome::class.java)
            startActivity(intent)
        }


        btnNext.setOnClickListener {
            val intent = Intent(this, WelcomeThreeActivity::class.java)
            startActivity(intent)
        }

        tvSkip.setOnClickListener {
            val intent = Intent(this, AuthSelectionActivity::class.java)
            startActivity(intent)
            finishAffinity() // Untuk menutup semua layar onboarding sebelumnya
        }

    }
}
