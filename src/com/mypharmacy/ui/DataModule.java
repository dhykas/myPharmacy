package com.mypharmacy.ui;

/**
 * Kontrak sederhana yang dipenuhi tiap panel modul agar MainFrame
 * dapat menampilkan judul dan jumlah data pada status bar.
 */
public interface DataModule {

    /** Judul untuk title bar, mis. "Form Data Pasien". */
    String getModuleTitle();

    /** Jumlah baris data yang sedang ditampilkan modul. */
    int getTotalData();
}
