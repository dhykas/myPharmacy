package com.mypharmacy.ui;

import com.mypharmacy.util.PlaceholderField;
import com.mypharmacy.util.UITheme;

import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JPanel;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

/**
 * Modul "Pembayaran".
 */
public class PembayaranPanel extends SimpleModulePanel {

    private final PlaceholderField txtPasien = new PlaceholderField("P-001", 12);
    private final PlaceholderField txtTotal = new PlaceholderField("contoh: 50000", 14);
    private final JComboBox<String> cbMetode =
            new JComboBox<>(new String[]{"Tunai", "Kartu Debit", "QRIS", "Transfer"});
    private final JComboBox<String> cbStatus =
            new JComboBox<>(new String[]{"Lunas", "Belum Lunas"});

    public PembayaranPanel(Runnable onChange) {
        super(onChange);
        init();
    }

    @Override
    protected String[] columns() {
        return new String[]{"ID Bayar", "ID Pasien", "Total (Rp)", "Metode", "Status"};
    }

    @Override
    protected String inputTitle() {
        return "Input Pembayaran";
    }

    @Override
    protected String listTitle() {
        return "Daftar Pembayaran";
    }

    @Override
    protected String idPrefix() {
        return "B";
    }

    @Override
    protected JComponent buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UITheme.PANEL_BG);
        GridBagConstraints g = new GridBagConstraints();

        cbMetode.setFont(UITheme.FONT_FIELD);
        cbStatus.setFont(UITheme.FONT_FIELD);
        UITheme.fixedHeight(txtPasien, 32);
        UITheme.fixedHeight(txtTotal, 32);
        UITheme.fixedHeight(cbMetode, 30);
        UITheme.fixedHeight(cbStatus, 30);

        UITheme.addFormRow(form, g, 0, "ID Bayar :", txtId, false);
        UITheme.addFormRow(form, g, 1, "ID Pasien :", txtPasien, false);
        UITheme.addFormRow(form, g, 2, "Total (Rp) :", txtTotal, false);
        UITheme.addFormRow(form, g, 3, "Metode :", cbMetode, false);
        UITheme.addFormRow(form, g, 4, "Status :", cbStatus, false);
        return form;
    }

    @Override
    protected Object[] buildRow() {
        if (txtPasien.getValue().isEmpty()) {
            warn("ID Pasien wajib diisi.");
            return null;
        }
        String total = txtTotal.getValue();
        if (total.isEmpty()) {
            warn("Total pembayaran wajib diisi.");
            return null;
        }
        try {
            Long.parseLong(total.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException ex) {
            warn("Total harus berupa angka.");
            return null;
        }
        return new Object[]{
                txtId.getText().trim(),
                txtPasien.getValue(),
                total,
                cbMetode.getSelectedItem(),
                cbStatus.getSelectedItem()
        };
    }

    @Override
    protected void clearFields() {
        txtPasien.setText("");
        txtTotal.setText("");
        cbMetode.setSelectedIndex(0);
        cbStatus.setSelectedIndex(0);
    }

    @Override
    protected void loadRow(int r) {
        txtId.setText(s(model.getValueAt(r, 0)));
        txtPasien.setText(s(model.getValueAt(r, 1)));
        txtTotal.setText(s(model.getValueAt(r, 2)));
        cbMetode.setSelectedItem(s(model.getValueAt(r, 3)));
        cbStatus.setSelectedItem(s(model.getValueAt(r, 4)));
    }

    @Override
    protected void seed() {
        model.addRow(new Object[]{"B-001", "P-021", "75000", "Tunai", "Lunas"});
        model.addRow(new Object[]{"B-002", "P-023", "120000", "QRIS", "Lunas"});
    }

    @Override
    public String getModuleTitle() {
        return "Form Pembayaran";
    }

    private String s(Object o) {
        return o == null ? "" : o.toString();
    }
}
