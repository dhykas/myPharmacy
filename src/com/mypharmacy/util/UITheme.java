package com.mypharmacy.util;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.Border;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.Insets;

/**
 * Kumpulan warna, font, dan helper komponen agar tampilan
 * konsisten dan menyerupai desain pada gambar.
 */
public final class UITheme {

    // Warna utama
    public static final Color HEADER_BLUE = new Color(0x2E6DB4);   // bar judul section
    public static final Color HEADER_BLUE_DARK = new Color(0x255A95);
    public static final Color TABLE_HEADER = new Color(0x2E6DB4);
    public static final Color TABLE_SELECT = new Color(0x3D7FCC);
    public static final Color FIELD_BORDER = new Color(0xBFC7D1);
    public static final Color BG = new Color(0xF2F4F7);
    public static final Color PANEL_BG = Color.WHITE;
    public static final Color TEXT_DARK = new Color(0x2A2A2A);
    public static final Color PLACEHOLDER = new Color(0x9AA0A6);

    // Tombol
    public static final Color BTN_LIGHT = new Color(0xFAFAFA);
    public static final Color BTN_LIGHT_BORDER = new Color(0xC4C4C4);
    public static final Color BTN_RED = new Color(0xC0392B);
    public static final Color BTN_RED_HOVER = new Color(0xA93226);

    public static final Font FONT_LABEL = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_FIELD = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_BUTTON = new Font("Segoe UI", Font.PLAIN, 13);

    private UITheme() {
    }

    /** Bar judul section berwarna biru dengan teks putih (mis. "Input Data Pasien"). */
    public static JPanel sectionHeader(String title) {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(HEADER_BLUE);
        bar.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        JLabel lbl = new JLabel(title);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(FONT_HEADER);
        bar.add(lbl, BorderLayout.WEST);
        bar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
        return bar;
    }

    /** Label form rata-kanan, mis. "Nama Pasien :". */
    public static JLabel formLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_LABEL);
        l.setForeground(TEXT_DARK);
        l.setHorizontalAlignment(JLabel.RIGHT);
        return l;
    }

    public static Border fieldBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(FIELD_BORDER, 1),
                BorderFactory.createEmptyBorder(6, 8, 6, 8));
    }

    /** Membuat tombol bergaya. {@code danger=true} -> tombol merah (Hapus). */
    public static JButton button(String text, boolean danger) {
        final JButton b = new JButton(text);
        b.setFont(FONT_BUTTON);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(true);
        if (danger) {
            b.setBackground(BTN_RED);
            b.setForeground(Color.WHITE);
            b.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BTN_RED.darker(), 1),
                    BorderFactory.createEmptyBorder(7, 18, 7, 18)));
        } else {
            b.setBackground(BTN_LIGHT);
            b.setForeground(TEXT_DARK);
            b.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BTN_LIGHT_BORDER, 1),
                    BorderFactory.createEmptyBorder(7, 18, 7, 18)));
        }
        return b;
    }

    public static void fixedHeight(JComponent c, int h) {
        Dimension d = c.getPreferredSize();
        c.setPreferredSize(new Dimension(d.width, h));
    }

    /**
     * Menambahkan satu baris "Label : [field]" ke panel berlayout GridBag.
     */
    public static void addFormRow(JPanel form, GridBagConstraints g, int row,
                                  String label, JComponent field, boolean stretch) {
        g.insets = new Insets(6, 6, 6, 6);
        g.gridx = 0;
        g.gridy = row;
        g.weightx = 0;
        g.fill = GridBagConstraints.NONE;
        g.anchor = GridBagConstraints.EAST;
        JLabel l = formLabel(label);
        l.setPreferredSize(new Dimension(120, 24));
        form.add(l, g);

        g.gridx = 1;
        g.anchor = GridBagConstraints.WEST;
        if (stretch) {
            g.weightx = 1;
            g.fill = GridBagConstraints.HORIZONTAL;
        } else {
            g.weightx = 0;
            g.fill = GridBagConstraints.NONE;
        }
        form.add(field, g);
    }
}
