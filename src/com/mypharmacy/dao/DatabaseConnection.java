package com.mypharmacy.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Pengelola koneksi ke database MySQL.
 *
 * Catatan penting:
 * - Kode ini hanya memakai paket {@code java.sql.*} (selalu tersedia di JDK),
 *   sehingga project tetap bisa dikompilasi WALAU driver MySQL belum ditambahkan.
 * - Driver di-load lewat nama string ("com.mysql.cj.jdbc.Driver"). Jika driver
 *   tidak ada atau server MySQL tidak hidup, aplikasi otomatis berjalan dalam
 *   "Mode Lokal" (data contoh disimpan di memori) sehingga tetap bisa dicoba.
 *
 * Cara mengaktifkan MySQL:
 * 1. Tambahkan file mysql-connector-j-x.x.x.jar ke folder lib/ (lihat lib/README_MYSQL.txt).
 * 2. Jalankan skrip database/setup_database.sql di MySQL Anda.
 * 3. Sesuaikan URL / USER / PASS di bawah bila perlu.
 */
public class DatabaseConnection {

    // Ubah sesuai konfigurasi MySQL Anda
    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DBNAME = "mypharmacy";
    private static final String USER = "root";
    private static final String PASS = "";

    private static final String URL =
            "jdbc:mysql://" + HOST + ":" + PORT + "/" + DBNAME
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    private static Connection connection;
    private static boolean connected = false;
    private static boolean alreadyTried = false;

    private DatabaseConnection() {
    }

    /**
     * Mengembalikan koneksi aktif, atau {@code null} jika MySQL tidak tersedia.
     */
    public static Connection getConnection() {
        if (connection != null) {
            return connection;
        }
        if (alreadyTried) {
            return null;
        }
        alreadyTried = true;
        try {
            Class.forName(DRIVER);
            connection = DriverManager.getConnection(URL, USER, PASS);
            connected = true;
            System.out.println("[myPharmacy] Berhasil terhubung ke MySQL.");
        } catch (Throwable e) {
            // ClassNotFoundException (driver belum ada) atau SQLException (server mati)
            connected = false;
            connection = null;
            System.out.println("[myPharmacy] MySQL tidak tersedia, berjalan dalam Mode Lokal. "
                    + "(" + e.getClass().getSimpleName() + ")");
        }
        return connection;
    }

    public static boolean isConnected() {
        getConnection();
        return connected;
    }

    public static void close() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException ignored) {
            }
            connection = null;
        }
    }
}
