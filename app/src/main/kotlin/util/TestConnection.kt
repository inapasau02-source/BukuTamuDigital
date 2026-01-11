package util

fun main() {
    try {
        Database.getConnection().use {
            println("✅ Koneksi database BERHASIL")
        }
    } catch (e: Exception) {
        println("❌ Koneksi database GAGAL")
        e.printStackTrace()
    }
}