package com.example.mengkilat

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView

class Welcome : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val btnNext = findViewById<Button>(R.id.btnNext)
        val tvSkip = findViewById<TextView>(R.id.tvSkip)


        btnNext.setOnClickListener {
            // pindah ke halaman login / onboarding berikutnya
            val intent = Intent(this, WelcomeTwoActivity::class.java)
            startActivity(intent)
            finish()
        }

        tvSkip.setOnClickListener {
            val intent = Intent(this, AuthSelectionActivity::class.java)
            startActivity(intent)
            finishAffinity() // Untuk menutup semua layar onboarding sebelumnya
        }

    }
}
