package com.example.mengkilat

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // 1. Inisialisasi View
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val tvFooterRegister = findViewById<TextView>(R.id.tvFooterRegister)
        val btnLoginSubmit = findViewById<MaterialButton>(R.id.btnLoginSubmit)

        val tilEmail = findViewById<TextInputLayout>(R.id.tilEmail)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val tilPassword = findViewById<TextInputLayout>(R.id.tilPassword)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)

        // 2. Fungsi Tombol Back
        btnBack?.setOnClickListener {
            finish()
        }

        // 3. Pindah ke Halaman Register
        tvFooterRegister?.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        // 4. Logika Validasi Login
        btnLoginSubmit?.setOnClickListener {
            val email = etEmail?.text.toString().trim()
            val password = etPassword?.text.toString().trim()

            // Reset pesan error sebelumnya
            tilEmail?.error = null
            tilPassword?.error = null

            when {
                email.isEmpty() -> {
                    tilEmail?.error = "Email wajib diisi, Bang!"
                    etEmail?.requestFocus()
                }
                password.isEmpty() -> {
                    tilPassword?.error = "Password jangan dikosongin ya!"
                    etPassword?.requestFocus()
                }
                else -> {
                    // Jika validasi lolos
                    Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()

                    val intent = Intent(this, DashboardActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            }
        }
    }
}
