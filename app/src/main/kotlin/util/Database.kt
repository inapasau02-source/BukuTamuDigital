package util

import java.sql.Connection
import java.sql.DriverManager

object Database {
    private const val url = "jdbc:mysql://localhost:3306/buku_tamu_db?serverTimezone=UTC"
    private const val user = "root"
    private const val password = ""

    fun getConnection(): Connection {
        return DriverManager.getConnection(url, user, password)
    }
}