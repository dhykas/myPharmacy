package com.mypharmacy;

import com.mypharmacy.ui.MainFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Titik masuk aplikasi myPharmacy.
 */
public class Main {

    public static void main(String[] args) {
        // Gunakan tampilan native sistem agar mirip dengan rancangan.
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // abaikan, pakai look & feel default
        }

        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
