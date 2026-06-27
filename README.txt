==================================================================
                       myPharmacy v1.0
        Aplikasi Manajemen Apotek / Klinik (Java Swing)
==================================================================

Dibuat dengan Java Swing untuk NetBeans (project berbasis Ant).
Tampilan dibuat semirip mungkin dengan rancangan yang diminta.


------------------------------------------------------------------
  FITUR
------------------------------------------------------------------
  * Data Pasien    : tambah, edit, hapus, cari (CRUD lengkap),
                     ID pasien otomatis (P-024, P-025, ...).
  * Resep Obat     : pencatatan resep (ID Pasien, nama obat,
                     dosis, jumlah, catatan).
  * Pembayaran     : transaksi (total, metode: Tunai/Kartu Debit/
                     QRIS/Transfer, status Lunas/Belum Lunas).
  * Booking Dokter : jadwal konsultasi (dokter, tanggal, jam,
                     keluhan).
  * Menu bar, header biru, tabel daftar, dan status bar sesuai
    rancangan.
  * Mendukung MySQL (opsional) ATAU Mode Lokal otomatis.


------------------------------------------------------------------
  KEBUTUHAN
------------------------------------------------------------------
  * JDK 8 atau lebih baru (disarankan JDK 17 / 21).
  * NetBeans IDE (versi apa pun yang mendukung project Java Ant).
  * (Opsional) MySQL Server + MySQL Connector/J untuk simpan data
    permanen -- lihat lib/README_MYSQL.txt.


------------------------------------------------------------------
  CARA MEMBUKA & MENJALANKAN DI NETBEANS
------------------------------------------------------------------
  1. Ekstrak file myPharmacy.rar.
  2. Buka NetBeans -> File -> Open Project...
  3. Arahkan ke folder "myPharmacy" lalu klik Open Project.
  4. Klik kanan project -> "Run" (atau tekan F6).
     - Bila MySQL belum disiapkan, aplikasi tetap jalan dalam
       "Mode Lokal" (status bar menampilkan keterangan ini).
  5. Selesai. Form "Data Pasien" akan muncul pertama kali.


------------------------------------------------------------------
  MENJALANKAN TANPA NETBEANS (opsional)
------------------------------------------------------------------
  Sudah disediakan file JAR siap jalan:
     dist/myPharmacy.jar
  Jalankan lewat terminal:
     java -jar dist/myPharmacy.jar
  atau klik dua kali file JAR tersebut (bila JRE terpasang).


------------------------------------------------------------------
  MENGAKTIFKAN MySQL (OPSIONAL)
------------------------------------------------------------------
  Lihat petunjuk lengkap di: lib/README_MYSQL.txt
  Skrip database tersedia di:  database/setup_database.sql


------------------------------------------------------------------
  STRUKTUR PROJECT
------------------------------------------------------------------
  myPharmacy/
   |- build.xml                  (skrip build Ant NetBeans)
   |- manifest.mf
   |- nbproject/                 (metadata project NetBeans)
   |- src/com/mypharmacy/
   |    |- Main.java             (titik masuk aplikasi)
   |    |- model/Pasien.java
   |    |- dao/DatabaseConnection.java
   |    |- dao/PasienDAO.java
   |    |- util/UITheme.java
   |    |- util/PlaceholderField.java
   |    |- ui/MainFrame.java     (jendela utama + menu + status bar)
   |    |- ui/DataPasienPanel.java
   |    |- ui/ResepObatPanel.java
   |    |- ui/PembayaranPanel.java
   |    |- ui/BookingDokterPanel.java
   |    |- ui/SimpleModulePanel.java
   |    |- ui/DataModule.java
   |- dist/myPharmacy.jar        (JAR siap jalan)
   |- lib/README_MYSQL.txt
   |- database/setup_database.sql
   |- README.txt                 (file ini)

==================================================================
