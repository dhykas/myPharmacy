-- =====================================================
--  myPharmacy - Skrip Database MySQL
--  Jalankan di phpMyAdmin / MySQL Workbench / mysql CLI
-- =====================================================

CREATE DATABASE IF NOT EXISTS mypharmacy
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_general_ci;

USE mypharmacy;

-- ---------- Tabel Pasien ----------
CREATE TABLE IF NOT EXISTS pasien (
    id            VARCHAR(10)  NOT NULL,
    nama          VARCHAR(100) NOT NULL,
    tgl_lahir     VARCHAR(20)  DEFAULT NULL,
    jenis_kelamin VARCHAR(15)  DEFAULT NULL,
    telepon       VARCHAR(20)  DEFAULT NULL,
    alamat        VARCHAR(255) DEFAULT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Data contoh (sesuai tampilan aplikasi)
INSERT INTO pasien (id, nama, tgl_lahir, jenis_kelamin, telepon, alamat) VALUES
    ('P-021', 'Siti Aminah',   '12/03/1990', 'Perempuan', '081234567890', 'Jl. Mawar No.5'),
    ('P-022', 'Budi Santoso',  '05/07/1985', 'Laki-laki', '089876543210', 'Jl. Melati No.2'),
    ('P-023', 'Rina Dewi',     '22/11/1998', 'Perempuan', '082345678901', 'Jl. Anggrek No.8')
ON DUPLICATE KEY UPDATE nama = VALUES(nama);

-- =====================================================
--  Catatan:
--  Aplikasi akan otomatis membuat tabel & data contoh ini
--  jika belum ada, jadi skrip ini opsional. Gunakan bila
--  Anda ingin menyiapkan database secara manual.
-- =====================================================
