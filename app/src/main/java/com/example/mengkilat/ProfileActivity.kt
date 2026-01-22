package com.example.mengkilat

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mengkilat.databinding.ActivityProfileBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Toolbar
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Logika untuk tombol Logout
        binding.btnLogout.setOnClickListener {
            val intent = Intent(this, AuthSelectionActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        // ==========================================================
        // === INI BAGIAN YANG DIPERBAIKI TOTAL ===
        // ==========================================================
        binding.menuHistory.setOnClickListener {
            // 1. Ambil pesanan terakhir dari SharedPreferences
            val lastOrder = getLastOrder()

            if (lastOrder != null) {
                // 2. Jika ada pesanan, buat Intent ke BookingSummaryActivity
                val intent = Intent(this, BookingSummaryActivity::class.java)

                // 3. Masukkan semua data dari pesanan terakhir ke dalam Intent
                intent.putExtra("SERVICE_NAME", lastOrder.service)
                intent.putExtra("CAR_TYPE", lastOrder.carType)
                intent.putExtra("DATE", lastOrder.date)
                intent.putExtra("TIME", lastOrder.time)
                intent.putExtra("PAYMENT_METHOD", lastOrder.paymentMethod)
                intent.putExtra("TOTAL_PRICE", lastOrder.totalPrice)

                // Tambahkan Extra untuk menandakan ini adalah mode "lihat riwayat"
                intent.putExtra("IS_HISTORY_MODE", true)

                // 4. Jalankan Activity
                startActivity(intent)
            } else {
                // Jika tidak ada riwayat sama sekali, beri tahu pengguna
                Toast.makeText(this, "Belum ada riwayat pesanan", Toast.LENGTH_SHORT).show()
                // Atau bisa juga diarahkan ke HistoryActivity yang akan menampilkan pesan kosong
                // startActivity(Intent(this, HistoryActivity::class.java))
            }
        }
    }

    // Fungsi untuk mengambil hanya pesanan TERAKHIR dari SharedPreferences
    private fun getLastOrder(): Order? {
        val sharedPreferences = getSharedPreferences("OrderHistory", Context.MODE_PRIVATE)
        val gson = Gson()
        val ordersJson = sharedPreferences.getString("orders", null)
        val type = object : TypeToken<ArrayList<Order>>() {}.type
        val orderList: ArrayList<Order> = gson.fromJson(ordersJson, type) ?: ArrayList()

        // Mengembalikan pesanan pertama dari daftar (yang merupakan pesanan terbaru)
        // atau null jika daftar kosong
        return orderList.firstOrNull()
    }
}
