package com.example.mengkilat

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BookingSummaryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_summary)

        // 1. Inisialisasi View (Pastikan ID di XML sesuai)
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val tvSummaryWashName = findViewById<TextView>(R.id.tvSummaryWashName)
        val tvSummaryService = findViewById<TextView>(R.id.tvSummaryService)
        val tvSummaryCar = findViewById<TextView>(R.id.tvSummaryCar)
        val tvSummaryPlate = findViewById<TextView>(R.id.tvSummaryPlate)
        val tvSummaryDate = findViewById<TextView>(R.id.tvSummaryDate)
        val tvSummaryTime = findViewById<TextView>(R.id.tvSummaryTime)
        val tvSummaryTotal = findViewById<TextView>(R.id.tvSummaryTotal)
        val btnKonfirmasiFinal = findViewById<Button>(R.id.btnKonfirmasiFinal)

        // 2. Mengambil data dari Intent (Bisa dari ConfirmBooking atau SuccessActivity)
        val washName = intent.getStringExtra("EXTRA_WASH_NAME")
        val serviceName = intent.getStringExtra("EXTRA_SERVICE")
        val carType = intent.getStringExtra("EXTRA_CAR_TYPE")
        val plateNumber = intent.getStringExtra("EXTRA_PLATE")
        val date = intent.getStringExtra("EXTRA_DATE")
        val time = intent.getStringExtra("EXTRA_TIME")
        val totalAmount = intent.getStringExtra("EXTRA_TOTAL")

        // 3. Menampilkan data ke TextView (Jika data null, tampilkan tanda "-")
        tvSummaryWashName.text = washName ?: "-"
        tvSummaryService.text = serviceName ?: "-"
        tvSummaryCar.text = carType ?: "-"
        tvSummaryPlate.text = plateNumber ?: "-"
        tvSummaryDate.text = date ?: "-"
        tvSummaryTime.text = time ?: "-"
        tvSummaryTotal.text = totalAmount ?: "Rp 0"

        // 4. Logika Tombol Kembali
        btnBack.setOnClickListener {
            onBackPressed()
        }

        // 5. Logika Tombol Selesaikan Booking (Kirim data ke SuccessActivity)
        btnKonfirmasiFinal.setOnClickListener {
            val intentToSuccess = Intent(this, SuccessActivity::class.java)

            // PENTING: Oper semua data ke SuccessActivity agar bisa dioper balik nanti
            intentToSuccess.putExtra("EXTRA_WASH_NAME", tvSummaryWashName.text.toString())
            intentToSuccess.putExtra("EXTRA_SERVICE", tvSummaryService.text.toString())
            intentToSuccess.putExtra("EXTRA_CAR_TYPE", tvSummaryCar.text.toString())
            intentToSuccess.putExtra("EXTRA_PLATE", tvSummaryPlate.text.toString())
            intentToSuccess.putExtra("EXTRA_DATE", tvSummaryDate.text.toString())
            intentToSuccess.putExtra("EXTRA_TIME", tvSummaryTime.text.toString())
            intentToSuccess.putExtra("EXTRA_TOTAL", tvSummaryTotal.text.toString())

            startActivity(intentToSuccess)

            // Tampilkan pesan sukses singkat
            Toast.makeText(this, "Booking Berhasil!", Toast.LENGTH_SHORT).show()

            // Selesaikan activity ini agar tidak menumpuk di stack
            finish()
        }
    }
}
