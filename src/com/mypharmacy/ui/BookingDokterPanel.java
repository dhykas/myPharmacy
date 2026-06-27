package com.mypharmacy.ui;

import com.mypharmacy.util.PlaceholderField;
import com.mypharmacy.util.UITheme;

import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JPanel;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

/**
 * Modul "Booking Dokter".
 */
public class BookingDokterPanel extends SimpleModulePanel {

    private final PlaceholderField txtNama = new PlaceholderField("Nama pasien", 24);
    private final JComboBox<String> cbDokter =
            new JComboBox<>(new String[]{"dr. Andi, Sp.PD", "dr. Sinta, Sp.A", "dr. Bagus, Sp.OG"});
    private final PlaceholderField txtTanggal = new PlaceholderField("dd/mm/yyyy", 10);
    private final PlaceholderField txtJam = new PlaceholderField("HH:mm", 8);
    private final PlaceholderField txtKeluhan = new PlaceholderField("Keluhan pasien", 24);

    public BookingDokterPanel(Runnable onChange) {
        super(onChange);
        init();
    }

    @Override
    protected String[] columns() {
        return new String[]{"ID Booking", "Nama Pasien", "Dokter", "Tanggal", "Jam", "Keluhan"};
    }

    @Override
    protected String inputTitle() {
        return "Input Booking Dokter";
    }

    @Override
    protected String listTitle() {
        return "Daftar Booking";
    }

    @Override
    protected String idPrefix() {
        return "BK";
    }

    @Override
    protected JComponent buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UITheme.PANEL_BG);
        GridBagConstraints g = new GridBagConstraints();

        cbDokter.setFont(UITheme.FONT_FIELD);
        UITheme.fixedHeight(txtNama, 32);
        UITheme.fixedHeight(cbDokter, 30);
        UITheme.fixedHeight(txtTanggal, 32);
        UITheme.fixedHeight(txtJam, 32);
        UITheme.fixedHeight(txtKeluhan, 32);

        UITheme.addFormRow(form, g, 0, "ID Booking :", txtId, false);
        UITheme.addFormRow(form, g, 1, "Nama Pasien :", txtNama, true);
        UITheme.addFormRow(form, g, 2, "Dokter :", cbDokter, false);
        UITheme.addFormRow(form, g, 3, "Tanggal :", txtTanggal, false);
        UITheme.addFormRow(form, g, 4, "Jam :", txtJam, false);
        UITheme.addFormRow(form, g, 5, "Keluhan :", txtKeluhan, true);
        return form;
    }

    @Override
    protected Object[] buildRow() {
        if (txtNama.getValue().isEmpty()) {
            warn("Nama pasien wajib diisi.");
            return null;
        }
        if (txtTanggal.getValue().isEmpty()) {
            warn("Tanggal booking wajib diisi.");
            return null;
        }
        return new Object[]{
                txtId.getText().trim(),
                txtNama.getValue(),
                cbDokter.getSelectedItem(),
                txtTanggal.getValue(),
                txtJam.getValue(),
                txtKeluhan.getValue()
        };
    }

    @Override
    protected void clearFields() {
        txtNama.setText("");
        cbDokter.setSelectedIndex(0);
        txtTanggal.setText("");
        txtJam.setText("");
        txtKeluhan.setText("");
    }

    @Override
    protected void loadRow(int r) {
        txtId.setText(s(model.getValueAt(r, 0)));
        txtNama.setText(s(model.getValueAt(r, 1)));
        cbDokter.setSelectedItem(s(model.getValueAt(r, 2)));
        txtTanggal.setText(s(model.getValueAt(r, 3)));
        txtJam.setText(s(model.getValueAt(r, 4)));
        txtKeluhan.setText(s(model.getValueAt(r, 5)));
    }

    @Override
    protected void seed() {
        model.addRow(new Object[]{"BK-001", "Siti Aminah", "dr. Andi, Sp.PD", "28/06/2026", "09:00", "Kontrol rutin"});
        model.addRow(new Object[]{"BK-002", "Budi Santoso", "dr. Sinta, Sp.A", "29/06/2026", "10:30", "Demam"});
    }

    @Override
    public String getModuleTitle() {
        return "Form Booking Dokter";
    }

    private String s(Object o) {
        return o == null ? "" : o.toString();
    }
}
