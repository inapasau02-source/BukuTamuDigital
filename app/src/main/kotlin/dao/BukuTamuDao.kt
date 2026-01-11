package dao

import model.BukuTamu
import util.Database
import java.sql.Timestamp
import java.time.LocalDate
import java.util.*

class BukuTamuDao {

    fun insert(b: BukuTamu) {
        val sql = "INSERT INTO buku_tamu (nama, instansi, keperluan, waktu_datang) VALUES (?, ?, ?, ?)"
        Database.getConnection().use { conn ->
            conn.prepareStatement(sql).use { stmt ->
                stmt.setString(1, b.nama)
                stmt.setString(2, b.instansi)
                stmt.setString(3, b.keperluan)
                stmt.setTimestamp(4, Timestamp.valueOf(b.waktuDatang))
                stmt.executeUpdate()
            }
        }
    }

    fun update(b: BukuTamu) {
        val sql = "UPDATE buku_tamu SET nama=?, instansi=?, keperluan=?, waktu_datang=? WHERE id=?"
        Database.getConnection().use { conn ->
            conn.prepareStatement(sql).use { stmt ->
                stmt.setString(1, b.nama)
                stmt.setString(2, b.instansi)
                stmt.setString(3, b.keperluan)
                stmt.setTimestamp(4, Timestamp.valueOf(b.waktuDatang))
                stmt.setInt(5, b.id)
                stmt.executeUpdate()
            }
        }
    }

    fun delete(id: Int) {
        val sql = "DELETE FROM buku_tamu WHERE id=?"
        Database.getConnection().use { conn ->
            conn.prepareStatement(sql).use { stmt ->
                stmt.setInt(1, id)
                stmt.executeUpdate()
            }
        }
    }

    fun getAll(): List<BukuTamu> {
        val list = mutableListOf<BukuTamu>()
        val sql = "SELECT * FROM buku_tamu ORDER BY waktu_datang DESC"
        Database.getConnection().use { conn ->
            conn.createStatement().use { stmt ->
                val rs = stmt.executeQuery(sql)
                while (rs.next()) {
                    list.add(
                        BukuTamu(
                            rs.getInt("id"),
                            rs.getString("nama"),
                            rs.getString("instansi"),
                            rs.getString("keperluan"),
                            rs.getTimestamp("waktu_datang").toLocalDateTime()
                        )
                    )
                }
            }
        }
        return list
    }

    fun getByTanggal(tanggal: String): List<BukuTamu> {
        val list = mutableListOf<BukuTamu>()
        val sql = "SELECT * FROM buku_tamu WHERE DATE(waktu_datang)=? ORDER BY waktu_datang DESC"
        Database.getConnection().use { conn ->
            conn.prepareStatement(sql).use { stmt ->
                stmt.setString(1, tanggal)
                val rs = stmt.executeQuery()
                while (rs.next()) {
                    list.add(
                        BukuTamu(
                            rs.getInt("id"),
                            rs.getString("nama"),
                            rs.getString("instansi"),
                            rs.getString("keperluan"),
                            rs.getTimestamp("waktu_datang").toLocalDateTime()
                        )
                    )
                }
            }
        }
        return list
    }
}