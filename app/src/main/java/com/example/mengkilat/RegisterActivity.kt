package com.example.mengkilat

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // 1. Inisialisasi View
        // Pastikan ID btnSignUpSubmit ada di file activity_register.xml
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val tvFooterLogin = findViewById<TextView>(R.id.tvFooterLogin)
        val btnSignUp = findViewById<AppCompatButton>(R.id.btnSignUpSubmit)

        // 2. Fungsi Tombol Kembali (Ikon panah)
        btnBack?.setOnClickListener {
            finish()
        }

        // 3. LOGIC TOMBOL SIGN UP (Pindah ke Login)
        btnSignUp?.setOnClickListener {
            // Berpindah ke LoginActivity
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            // finish() digunakan agar user tidak bisa kembali ke halaman register setelah sukses
            finish()
        }

        // 4. Fungsi Teks "Login" di bagian bawah (Footer)
        tvFooterLogin?.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
