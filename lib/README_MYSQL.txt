==================================================================
  CARA MENGAKTIFKAN KONEKSI MySQL (OPSIONAL)
==================================================================

Aplikasi myPharmacy BISA LANGSUNG DIJALANKAN TANPA MySQL.
Tanpa MySQL, aplikasi berjalan dalam "Mode Lokal" (data disimpan
di memori, akan hilang saat aplikasi ditutup) -- semua fitur tetap
berfungsi untuk demo/latihan.

Jika Anda ingin menyimpan data secara permanen ke MySQL, ikuti
langkah berikut:

------------------------------------------------------------------
1. UNDUH MySQL CONNECTOR/J (JDBC Driver)
------------------------------------------------------------------
   Unduh file JAR dari situs resmi:
     https://dev.mysql.com/downloads/connector/j/
   Pilih "Platform Independent" lalu ambil file:
     mysql-connector-j-8.4.0.jar  (atau versi terbaru)

   Letakkan file JAR tersebut di dalam folder "lib" ini, sehingga
   menjadi:
     lib/mysql-connector-j-8.4.0.jar

------------------------------------------------------------------
2. TAMBAHKAN JAR KE PROJECT DI NETBEANS
------------------------------------------------------------------
   - Buka project myPharmacy di NetBeans.
   - Klik kanan pada node "Libraries" -> "Add JAR/Folder..."
   - Pilih file lib/mysql-connector-j-8.4.0.jar
   - Klik Open.

   (project.properties sudah menunjuk ke nama file
    mysql-connector-j-8.4.0.jar, jadi jika nama persis sama,
    NetBeans akan langsung mengenalinya.)

------------------------------------------------------------------
3. SIAPKAN DATABASE
------------------------------------------------------------------
   - Pastikan MySQL server berjalan (mis. lewat XAMPP / Laragon).
   - Jalankan skrip: database/setup_database.sql
     (atau biarkan aplikasi membuat tabel otomatis).

------------------------------------------------------------------
4. SESUAIKAN PENGATURAN KONEKSI (bila perlu)
------------------------------------------------------------------
   Buka file:
     src/com/mypharmacy/dao/DatabaseConnection.java
   Sesuaikan nilai berikut dengan konfigurasi MySQL Anda:
     HOST     = "localhost"
     PORT     = "3306"
     DBNAME   = "mypharmacy"
     USER     = "root"
     PASSWORD = ""        <-- isi bila MySQL Anda pakai password

   Jalankan ulang aplikasi. Status bar di bawah akan menampilkan
   "Terhubung ke MySQL" bila koneksi berhasil.
==================================================================
