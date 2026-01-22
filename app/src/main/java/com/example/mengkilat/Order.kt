package com.example.mengkilat

// Data class untuk merepresentasikan satu objek pesanan
data class Order(
    val washName: String,
    val service: String,
    val carType: String,
    val date: String,
    val time: String,
    val paymentMethod: String,
    val totalPrice: String,
    // Kita bisa tambahkan ID unik untuk setiap pesanan, misalnya berdasarkan waktu pembuatannya
    val orderId: Long = System.currentTimeMillis()
)
