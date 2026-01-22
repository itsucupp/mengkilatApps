package com.example.mengkilat

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mengkilat.databinding.ActivityBookingBinding // <- 1. Import kelas binding

class BookingActivity : AppCompatActivity() {

    // 2. Deklarasikan variabel untuk binding
    private lateinit var binding: ActivityBookingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 3. Inisialisasi binding dan tampilkan layout
        binding = ActivityBookingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Panggil fungsi untuk mengatur semua listener klik
        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Akses semua view melalui 'binding', ini 100% aman dari NullPointerException

        // Listener untuk tombol back
        binding.btnBack.setOnClickListener {
            finish() // Kembali ke activity sebelumnya
        }

        // Listener untuk layanan
        binding.cardBasicWash.setOnClickListener {
            pindahKeDetailService("Basic Wash")
        }

        binding.cardDeepClean.setOnClickListener {
            pindahKeDetailService("Deep Clean")
        }

        binding.cardPolish.setOnClickListener {
            pindahKeDetailService("Polish") // Contoh
        }

        // Listener untuk navigasi bawah
        binding.btnHome.setOnClickListener {
            val intent = Intent(this, DashboardActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }

        // Listener untuk tombol navigasi profil
        binding.btnProfileNav.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }

    // Fungsi bantuan untuk pindah ke halaman detail
    private fun pindahKeDetailService(namaService: String) {
        val intent = Intent(this, BookServicesActivity::class.java)
        intent.putExtra("SERVICE_NAME", namaService)
        startActivity(intent)
    }
}
