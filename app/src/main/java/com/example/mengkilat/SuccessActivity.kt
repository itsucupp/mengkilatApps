package com.example.mengkilat

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class SuccessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_success)

        // 1. Ambil SEMUA data yang dikirim dari Summary sebelumnya
        // Pastikan nama EXTRA_ ini sama persis dengan yang dikirim dari Summary
        val washName = intent.getStringExtra("EXTRA_WASH_NAME")
        val service = intent.getStringExtra("EXTRA_SERVICE")
        val car = intent.getStringExtra("EXTRA_CAR_TYPE") // Sesuaikan dengan key di Summary
        val plate = intent.getStringExtra("EXTRA_PLATE")
        val date = intent.getStringExtra("EXTRA_DATE")
        val time = intent.getStringExtra("EXTRA_TIME")
        val total = intent.getStringExtra("EXTRA_TOTAL")

        // 2. Inisialisasi Tombol
        val btnViewBooking = findViewById<AppCompatButton>(R.id.btnViewBooking)
        val btnBackHome = findViewById<AppCompatButton>(R.id.btnBackHome)

        // 3. Logic Tombol View My Booking (Kirim balik semua data ke Summary)
        btnViewBooking.setOnClickListener {
            val intent = Intent(this, BookingSummaryActivity::class.java)

            // Kirim balik semua data agar di Summary tidak muncul tanda strip (-)
            intent.putExtra("EXTRA_WASH_NAME", washName)
            intent.putExtra("EXTRA_SERVICE", service)
            intent.putExtra("EXTRA_CAR_TYPE", car)
            intent.putExtra("EXTRA_PLATE", plate)
            intent.putExtra("EXTRA_DATE", date)
            intent.putExtra("EXTRA_TIME", time)
            intent.putExtra("EXTRA_TOTAL", total)

            startActivity(intent)
            finish() // Tutup halaman success agar tidak menumpuk
        }

        // 4. Logic Tombol Back to Home
        btnBackHome.setOnClickListener {
            val intent = Intent(this, DashboardActivity::class.java)
            // Clear task agar tidak bisa di back lagi ke halaman success
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
