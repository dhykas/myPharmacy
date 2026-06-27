package com.mypharmacy.util;

import javax.swing.JTextField;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.FontMetrics;

/**
 * JTextField yang menampilkan teks petunjuk (placeholder) berwarna abu-abu
 * ketika field masih kosong, seperti "Masukkan nama lengkap" pada gambar.
 *
 * Placeholder hanya digambar, BUKAN nilai sebenarnya, sehingga getText()
 * tetap mengembalikan string kosong saat belum diisi.
 */
public class PlaceholderField extends JTextField {

    private final String placeholder;

    public PlaceholderField(String placeholder, int columns) {
        super(columns);
        this.placeholder = placeholder;
        setFont(UITheme.FONT_FIELD);
        setBorder(UITheme.fieldBorder());
    }

    public String getValue() {
        return getText().trim();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (placeholder == null || placeholder.isEmpty() || !getText().isEmpty()) {
            return;
        }
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(UITheme.PLACEHOLDER);
        g2.setFont(getFont());
        Insets ins = getInsets();
        FontMetrics fm = g2.getFontMetrics();
        int x = ins.left + 2;
        int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(placeholder, x, y);
        g2.dispose();
    }
}
