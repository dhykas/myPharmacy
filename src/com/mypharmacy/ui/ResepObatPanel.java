package com.mypharmacy.ui;

import com.mypharmacy.util.PlaceholderField;
import com.mypharmacy.util.UITheme;

import javax.swing.JComponent;
import javax.swing.JPanel;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

/**
 * Modul "Resep Obat".
 */
public class ResepObatPanel extends SimpleModulePanel {

    private final PlaceholderField txtPasien = new PlaceholderField("P-001", 12);
    private final PlaceholderField txtObat = new PlaceholderField("Nama obat", 24);
    private final PlaceholderField txtDosis = new PlaceholderField("mis. 3x1 sehari", 16);
    private final PlaceholderField txtJumlah = new PlaceholderField("Jumlah", 8);
    private final PlaceholderField txtCatatan = new PlaceholderField("Catatan tambahan", 24);

    public ResepObatPanel(Runnable onChange) {
        super(onChange);
        init();
    }

    @Override
    protected String[] columns() {
        return new String[]{"ID Resep", "ID Pasien", "Nama Obat", "Dosis", "Jumlah", "Catatan"};
    }

    @Override
    protected String inputTitle() {
        return "Input Resep Obat";
    }

    @Override
    protected String listTitle() {
        return "Daftar Resep";
    }

    @Override
    protected String idPrefix() {
        return "R";
    }

    @Override
    protected JComponent buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UITheme.PANEL_BG);
        GridBagConstraints g = new GridBagConstraints();

        UITheme.fixedHeight(txtPasien, 32);
        UITheme.fixedHeight(txtObat, 32);
        UITheme.fixedHeight(txtDosis, 32);
        UITheme.fixedHeight(txtJumlah, 32);
        UITheme.fixedHeight(txtCatatan, 32);

        UITheme.addFormRow(form, g, 0, "ID Resep :", txtId, false);
        UITheme.addFormRow(form, g, 1, "ID Pasien :", txtPasien, false);
        UITheme.addFormRow(form, g, 2, "Nama Obat :", txtObat, true);
        UITheme.addFormRow(form, g, 3, "Dosis :", txtDosis, false);
        UITheme.addFormRow(form, g, 4, "Jumlah :", txtJumlah, false);
        UITheme.addFormRow(form, g, 5, "Catatan :", txtCatatan, true);
        return form;
    }

    @Override
    protected Object[] buildRow() {
        if (txtPasien.getValue().isEmpty()) {
            warn("ID Pasien wajib diisi.");
            return null;
        }
        if (txtObat.getValue().isEmpty()) {
            warn("Nama obat wajib diisi.");
            return null;
        }
        return new Object[]{
                txtId.getText().trim(),
                txtPasien.getValue(),
                txtObat.getValue(),
                txtDosis.getValue(),
                txtJumlah.getValue(),
                txtCatatan.getValue()
        };
    }

    @Override
    protected void clearFields() {
        txtPasien.setText("");
        txtObat.setText("");
        txtDosis.setText("");
        txtJumlah.setText("");
        txtCatatan.setText("");
    }

    @Override
    protected void loadRow(int r) {
        txtId.setText(s(model.getValueAt(r, 0)));
        txtPasien.setText(s(model.getValueAt(r, 1)));
        txtObat.setText(s(model.getValueAt(r, 2)));
        txtDosis.setText(s(model.getValueAt(r, 3)));
        txtJumlah.setText(s(model.getValueAt(r, 4)));
        txtCatatan.setText(s(model.getValueAt(r, 5)));
    }

    @Override
    protected void seed() {
        model.addRow(new Object[]{"R-001", "P-021", "Paracetamol 500mg", "3x1 sehari", "10", "Sesudah makan"});
        model.addRow(new Object[]{"R-002", "P-022", "Amoxicillin 500mg", "3x1 sehari", "15", "Habiskan"});
    }

    @Override
    public String getModuleTitle() {
        return "Form Resep Obat";
    }

    private String s(Object o) {
        return o == null ? "" : o.toString();
    }
}
