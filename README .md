# BukuTamuDigital

**Aplikasi Buku Tamu Digital berbasis Kotlin & MySQL**  
Mencatat kunjungan tamu dengan mudah: input nama, instansi, keperluan, waktu datang, filter berdasarkan tanggal, update, hapus, dan reset data.

---

## 🖥️ Screenshot

![Gui.png](screenshots/Gui.png)
---

## ⚙️ Fitur
- Input data tamu: nama, instansi, keperluan, waktu datang
- Filter kunjungan berdasarkan tanggal
- Update data tamu
- Hapus data satu atau beberapa sekaligus dengan konfirmasi
- Reset form
- Tampilan profesional, user-friendly

---

## 💻 Teknologi
- **Bahasa Pemrograman:** Kotlin
- **Database:** MySQL (via XAMPP)
- **Build System:** Gradle (Kotlin DSL)
- **JDK:** 21
- **UI:** Swing

---

## 📝 Cara Jalankan

### 1. Clone repository
```bash
git clone https://github.com/username/BukuTamuDigital.git
cd BukuTamuDigital
2. Jalankan database
Pastikan MySQL/XAMPP berjalan
Import database backup (.sql) yang ada di folder database/:

Bash
mysql -u root -p < database/buku_tamu.sql
Atau via phpMyAdmin → Import → pilih file database/buku_tamu.sql
Pastikan username/password MySQL sesuai dengan konfigurasi util/Database.kt
3. Jalankan aplikasi via IDE
Buka project di IntelliJ IDEA
Run MainFrame.kt
4. Build .jar fatJar

Bash
.\gradlew.bat clean fatJar
File .jar hasil build ada di:


app\build\libs\BukuTamuDigital-1.0.jar
5. Jalankan .jar langsung

Bash
java -jar app\build\libs\BukuTamuDigital-1.0.jar
Bisa juga double-click jika Java sudah di-install
🔧 Konfigurasi Database
File koneksi ada di util/Database.kt.
Pastikan url, user, dan password sesuai dengan MySQL kamu.

Kotlin
object Database {
    private const val url = "jdbc:mysql://localhost:3306/buku_tamu"
    private const val user = "root"
    private const val password = ""

    fun getConnection(): Connection = DriverManager.getConnection(url, user, password)
}
📌 Catatan
.jar sudah fatJar, termasuk semua dependency
Pastikan MySQL berjalan sebelum menjalankan aplikasi
Fitur filter menggunakan tanggal untuk menampilkan kunjungan per hari
Backup database ada di folder database/buku_tamu.sql