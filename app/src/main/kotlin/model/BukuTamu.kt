package model

import java.time.LocalDateTime

data class BukuTamu(
    val id: Int,
    val nama: String,
    val instansi: String,
    val keperluan: String,
    val waktuDatang: LocalDateTime
)