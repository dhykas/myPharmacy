package com.mypharmacy.model;

/**
 * Model data untuk satu Pasien.
 */
public class Pasien {

    private String id;
    private String nama;
    private String tglLahir;       // format dd/MM/yyyy (disimpan sebagai teks agar sederhana)
    private String jenisKelamin;   // "Laki-laki" / "Perempuan"
    private String telepon;
    private String alamat;

    public Pasien() {
    }

    public Pasien(String id, String nama, String tglLahir,
                  String jenisKelamin, String telepon, String alamat) {
        this.id = id;
        this.nama = nama;
        this.tglLahir = tglLahir;
        this.jenisKelamin = jenisKelamin;
        this.telepon = telepon;
        this.alamat = alamat;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getTglLahir() {
        return tglLahir;
    }

    public void setTglLahir(String tglLahir) {
        this.tglLahir = tglLahir;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public String getTelepon() {
        return telepon;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public Object[] toRow() {
        return new Object[]{id, nama, tglLahir, jenisKelamin, telepon, alamat};
    }
}
