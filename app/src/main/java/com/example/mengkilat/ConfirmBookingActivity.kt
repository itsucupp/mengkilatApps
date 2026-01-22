package com.example.mengkilat // Sesuaikan dengan nama package aplikasi Abang

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import java.util.*

class ConfirmBookingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirm_booking)

        // 1. Inisialisasi View dari XML
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val etCarType = findViewById<EditText>(R.id.etCarType)
        val etPlateNumber = findViewById<EditText>(R.id.etPlateNumber)
        val cardDate = findViewById<CardView>(R.id.cardDate)
        val tvDateDisplay = findViewById<TextView>(R.id.tvDateDisplay)
        val cardTime = findViewById<CardView>(R.id.cardTime)
        val tvTimeDisplay = findViewById<TextView>(R.id.tvTimeDisplay)
        val btnStartWash = findViewById<Button>(R.id.btnStartWash)

        // 2. Fungsi Tombol Kembali
        btnBack.setOnClickListener {
            onBackPressed()
        }

        // 3. Fungsi Memilih Tanggal (DatePicker)
        cardDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
                val dateString = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                tvDateDisplay.text = dateString
            }, year, month, day)

            datePickerDialog.show()
        }

        // 4. Fungsi Memilih Waktu (TimePicker)
        cardTime.setOnClickListener {
            val calendar = Calendar.getInstance()
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val minute = calendar.get(Calendar.MINUTE)

            val timePickerDialog = TimePickerDialog(this, { _, selectedHour, selectedMinute ->
                val timeString = String.format("%02d:%02d", selectedHour, selectedMinute)
                tvTimeDisplay.text = timeString
            }, hour, minute, true)

            timePickerDialog.show()
        }

        // 5. Fungsi Tombol Mulai Mencuci (Kirim Data ke Summary)
        btnStartWash.setOnClickListener {
            val carType = etCarType.text.toString().trim()
            val plateNumber = etPlateNumber.text.toString().trim()
            val selectedDate = tvDateDisplay.text.toString()
            val selectedTime = tvTimeDisplay.text.toString()

            // Validasi sederhana agar data tidak kosong
            if (carType.isEmpty() || plateNumber.isEmpty() || selectedDate == "dd/mm/yyyy" || selectedTime == "-- : --") {
                Toast.makeText(this, "Harap lengkapi semua data!", Toast.LENGTH_SHORT).show()
            } else {
                // Pindah ke BookingSummaryActivity sambil membawa data
                val intent = Intent(this, BookingSummaryActivity::class.java)
                intent.putExtra("EXTRA_CAR_TYPE", carType)
                intent.putExtra("EXTRA_PLATE", plateNumber)
                intent.putExtra("EXTRA_DATE", selectedDate)
                intent.putExtra("EXTRA_TIME", selectedTime)

                // Opsional: Data statis yang bisa Abang sesuaikan
                intent.putExtra("EXTRA_WASH_NAME", "Ucup Car Wash")
                intent.putExtra("EXTRA_SERVICE", "Deep Clean")
                intent.putExtra("EXTRA_TOTAL", "Rp 50.000")

                startActivity(intent)
            }
        }
    }
}
