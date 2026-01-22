package com.example.mengkilat

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class BookServicesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_services)

        // 1. Logika tombol back
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }

        // 2. Logika tombol Lanjutkan
        // SEKARANG TUJUANNYA BENAR: Ke ConfirmBookingActivity untuk INPUT DATA
        val btnContinue = findViewById<AppCompatButton>(R.id.btnContinue)
        btnContinue.setOnClickListener {
            val intent = Intent(this, ConfirmBookingActivity::class.java)
            startActivity(intent)
        }
    }
}
