package com.example.mengkilat

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView // Import CardView karena di XML kita pakai CardView

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // 1. Logika klik pada Card Ucup Car Wash (Gunakan CardView jika di XML pakai CardView)
        // Jika Abang mengikuti kode sebelumnya, ID-nya adalah cardPlatinum atau bungkus rekomendasinya
        // Saya ganti ke pencarian yang lebih umum agar tidak error:
        val itemCarWash = findViewById<CardView>(R.id.cardUcupWash)

        itemCarWash?.setOnClickListener {
            val intent = Intent(this, BookingActivity::class.java)
            startActivity(intent)
        }

        // 2. Logika klik pada Icon Booking di Bottom Nav
        // Pastikan di activity_dashboard.xml, ImageView pesanan sudah ada ID ini:
        val btnBookingNav = findViewById<LinearLayout>(R.id.btnBookingNav)

        btnBookingNav?.setOnClickListener {
            val intent = Intent(this, BookingActivity::class.java)
            startActivity(intent)
        }

        // 3. Logika klik pada Icon Profil di Bottom Nav
        // Pastikan di activity_dashboard.xml, LinearLayout untuk profil sudah ada ID ini:
        val btnProfileNav = findViewById<LinearLayout>(R.id.btnProfileNav)

        btnProfileNav?.setOnClickListener {
            // Membuat Intent untuk pindah ke ProfileActivity
            val intent = Intent(this, ProfileActivity::class.java)
            // Memulai ProfileActivity
            startActivity(intent)
        }
    }
}
