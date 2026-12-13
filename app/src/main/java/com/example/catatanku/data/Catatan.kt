package com.example.catatanku.data

/**
 * Model sederhana untuk satu catatan.
 * id     = nomor unik catatan di database
 * judul  = judul catatan
 * isi    = isi catatan
 */
data class Catatan(
    val id: Int,
    val judul: String,
    val isi: String
)
