package com.mypharmacy.ui;

import com.mypharmacy.dao.PasienDAO;
import com.mypharmacy.model.Pasien;
import com.mypharmacy.util.PlaceholderField;
import com.mypharmacy.util.UITheme;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;

/**
 * Form "Input Data Pasien" beserta tabel "Daftar Pasien".
 * Tampilan dibuat semirip mungkin dengan rancangan pada gambar.
 */
public class DataPasienPanel extends JPanel implements DataModule {

    private final PasienDAO dao = new PasienDAO();
    private final Runnable onChange;

    private final JTextField txtId = new JTextField(10);
    private final PlaceholderField txtNama = new PlaceholderField("Masukkan nama lengkap", 30);
    private final PlaceholderField txtTgl = new PlaceholderField("dd/mm/yyyy", 8);
    private final JComboBox<String> cbKelamin =
            new JComboBox<>(new String[]{"-- Pilih --", "Laki-laki", "Perempuan"});
    private final PlaceholderField txtTelepon = new PlaceholderField("08xxxxxxxxxx", 20);
    private final PlaceholderField txtAlamat = new PlaceholderField("Alamat lengkap pasien", 30);

    private final DefaultTableModel tableModel;
    private final JTable table;

    private String currentKeyword = null;

    public DataPasienPanel(Runnable onChange) {
        this.onChange = onChange;
        setLayout(new BorderLayout());
        setBackground(UITheme.BG);

        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Nama Pasien", "Tgl. Lahir", "Jenis Kelamin", "No. Telepon", "Alamat"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        table = new JTable(tableModel);

        add(buildInputSection(), BorderLayout.NORTH);
        add(buildListSection(), BorderLayout.CENTER);

        styleTable();
        wireEvents();

        resetForm();
        refreshTable();
    }

    // ----------------------------------------------------- bagian input form
    private JComponent buildInputSection() {
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(UITheme.PANEL_BG);
        container.setBorder(BorderFactory.createEmptyBorder(8, 10, 4, 10));

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setBackground(UITheme.PANEL_BG);
        wrap.setBorder(BorderFactory.createLineBorder(UITheme.FIELD_BORDER, 1));
        wrap.add(UITheme.sectionHeader("Input Data Pasien"), BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UITheme.PANEL_BG);
        form.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.anchor = GridBagConstraints.WEST;

        txtId.setEditable(false);
        txtId.setFont(UITheme.FONT_FIELD);
        txtId.setBorder(UITheme.fieldBorder());
        txtId.setBackground(new Color(0xF0F0F0));
        cbKelamin.setFont(UITheme.FONT_FIELD);

        UITheme.fixedHeight(txtId, 30);
        UITheme.fixedHeight(txtNama, 32);
        UITheme.fixedHeight(txtTgl, 32);
        UITheme.fixedHeight(cbKelamin, 30);
        UITheme.fixedHeight(txtTelepon, 32);
        UITheme.fixedHeight(txtAlamat, 32);

        int row = 0;
        // ID Pasien + label (otomatis)
        addLabel(form, g, "ID Pasien :", row);
        JPanel idRow = new JPanel(new BorderLayout(8, 0));
        idRow.setOpaque(false);
        idRow.add(txtId, BorderLayout.WEST);
        JLabel otomatis = new JLabel("(otomatis)");
        otomatis.setForeground(UITheme.PLACEHOLDER);
        otomatis.setFont(UITheme.FONT_LABEL);
        idRow.add(otomatis, BorderLayout.CENTER);
        addField(form, g, idRow, row, false);

        row++;
        addLabel(form, g, "Nama Pasien :", row);
        addField(form, g, txtNama, row, true);

        row++;
        addLabel(form, g, "Tgl. Lahir :", row);
        addField(form, g, txtTgl, row, false);

        row++;
        addLabel(form, g, "Jenis Kelamin :", row);
        addField(form, g, cbKelamin, row, false);

        row++;
        addLabel(form, g, "No. Telepon :", row);
        addField(form, g, txtTelepon, row, true);

        row++;
        addLabel(form, g, "Alamat :", row);
        addField(form, g, txtAlamat, row, true);

        // baris tombol
        row++;
        g.gridx = 1;
        g.gridy = row;
        g.weightx = 1;
        g.fill = GridBagConstraints.NONE;
        g.anchor = GridBagConstraints.CENTER;
        g.insets = new Insets(14, 6, 4, 6);
        form.add(buildButtons(), g);

        wrap.add(form, BorderLayout.CENTER);
        container.add(wrap, BorderLayout.CENTER);
        return container;
    }

    private void addLabel(JPanel form, GridBagConstraints g, String text, int row) {
        g.gridx = 0;
        g.gridy = row;
        g.weightx = 0;
        g.fill = GridBagConstraints.NONE;
        g.anchor = GridBagConstraints.EAST;
        JLabel l = UITheme.formLabel(text);
        l.setPreferredSize(new Dimension(110, 24));
        form.add(l, g);
    }

    private void addField(JPanel form, GridBagConstraints g, JComponent field, int row, boolean stretch) {
        g.gridx = 1;
        g.gridy = row;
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

    private JPanel buildButtons() {
        JPanel p = new JPanel();
        p.setOpaque(false);
        JButton bSimpan = UITheme.button("Simpan", false);
        JButton bEdit = UITheme.button("Edit", false);
        JButton bHapus = UITheme.button("Hapus", true);
        JButton bBatal = UITheme.button("Batal", false);
        JButton bCari = UITheme.button("Cari", false);

        bSimpan.addActionListener(e -> doSimpan());
        bEdit.addActionListener(e -> doEdit());
        bHapus.addActionListener(e -> doHapus());
        bBatal.addActionListener(e -> doBatal());
        bCari.addActionListener(e -> doCari());

        p.add(bSimpan);
        p.add(bEdit);
        p.add(bHapus);
        p.add(bBatal);
        p.add(bCari);
        return p;
    }

    // ------------------------------------------------------ bagian tabel list
    private JComponent buildListSection() {
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(UITheme.PANEL_BG);
        container.setBorder(BorderFactory.createEmptyBorder(4, 10, 10, 10));

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setBorder(BorderFactory.createLineBorder(UITheme.FIELD_BORDER, 1));
        wrap.add(UITheme.sectionHeader("Daftar Pasien"), BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        wrap.add(scroll, BorderLayout.CENTER);

        container.add(wrap, BorderLayout.CENTER);
        return container;
    }

    private void styleTable() {
        table.setRowHeight(24);
        table.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        table.setGridColor(new Color(0xE0E0E0));
        table.setSelectionBackground(UITheme.TABLE_SELECT);
        table.setSelectionForeground(Color.WHITE);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setShowGrid(true);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(0, 28));
        DefaultTableCellRenderer hr = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel,
                                                           boolean foc, int r, int c) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                l.setBackground(UITheme.TABLE_HEADER);
                l.setForeground(Color.WHITE);
                l.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
                l.setOpaque(true);
                l.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
                return l;
            }
        };
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setHeaderRenderer(hr);
        }
        // sedikit atur lebar kolom agar mirip gambar
        int[] widths = {50, 140, 90, 130, 125, 165};
        for (int i = 0; i < widths.length && i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
    }

    private void wireEvents() {
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectionToForm();
            }
        });
    }

    // -------------------------------------------------------------- aksi CRUD
    private void doSimpan() {
        Pasien p = readForm(true);
        if (p == null) {
            return;
        }
        if (dao.save(p)) {
            info("Data pasien berhasil disimpan.");
            resetForm();
            refreshTable();
            notifyChange();
        } else {
            error("Gagal menyimpan data. Pastikan ID belum dipakai.");
        }
    }

    private void doEdit() {
        int sel = table.getSelectedRow();
        if (sel < 0) {
            error("Pilih dulu salah satu baris pada Daftar Pasien yang ingin diubah.");
            return;
        }
        Pasien p = readForm(false);
        if (p == null) {
            return;
        }
        if (dao.update(p)) {
            info("Data pasien berhasil diperbarui.");
            resetForm();
            refreshTable();
            notifyChange();
        } else {
            error("Gagal memperbarui data.");
        }
    }

    private void doHapus() {
        int sel = table.getSelectedRow();
        if (sel < 0) {
            error("Pilih dulu baris yang ingin dihapus pada Daftar Pasien.");
            return;
        }
        String id = String.valueOf(tableModel.getValueAt(sel, 0));
        String nama = String.valueOf(tableModel.getValueAt(sel, 1));
        int konf = JOptionPane.showConfirmDialog(this,
                "Hapus data pasien:\n" + id + " - " + nama + " ?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (konf == JOptionPane.YES_OPTION) {
            if (dao.delete(id)) {
                info("Data pasien dihapus.");
                resetForm();
                refreshTable();
                notifyChange();
            } else {
                error("Gagal menghapus data.");
            }
        }
    }

    private void doBatal() {
        currentKeyword = null;
        resetForm();
        refreshTable();
        table.clearSelection();
    }

    private void doCari() {
        String key = JOptionPane.showInputDialog(this,
                "Masukkan kata kunci (nama / ID / telepon / alamat):",
                "Cari Pasien", JOptionPane.QUESTION_MESSAGE);
        if (key == null) {
            return; // dibatalkan
        }
        currentKeyword = key.trim().isEmpty() ? null : key.trim();
        refreshTable();
        notifyChange();
    }

    // --------------------------------------------------------------- bantu UI
    private Pasien readForm(boolean isNew) {
        String nama = txtNama.getValue();
        String tgl = txtTgl.getValue();
        String kelamin = String.valueOf(cbKelamin.getSelectedItem());
        String telp = txtTelepon.getValue();
        String alamat = txtAlamat.getValue();

        if (nama.isEmpty()) {
            error("Nama pasien wajib diisi.");
            txtNama.requestFocus();
            return null;
        }
        if (cbKelamin.getSelectedIndex() == 0) {
            error("Silakan pilih jenis kelamin.");
            return null;
        }
        String id = txtId.getText().trim();
        return new Pasien(id, nama, tgl, kelamin, telp, alamat);
    }

    private void loadSelectionToForm() {
        int sel = table.getSelectedRow();
        if (sel < 0) {
            return;
        }
        txtId.setText(str(tableModel.getValueAt(sel, 0)));
        txtNama.setText(str(tableModel.getValueAt(sel, 1)));
        txtTgl.setText(str(tableModel.getValueAt(sel, 2)));
        String k = str(tableModel.getValueAt(sel, 3));
        cbKelamin.setSelectedItem(k.isEmpty() ? "-- Pilih --" : k);
        txtTelepon.setText(str(tableModel.getValueAt(sel, 4)));
        txtAlamat.setText(str(tableModel.getValueAt(sel, 5)));
    }

    private void resetForm() {
        txtId.setText(dao.nextId());
        txtNama.setText("");
        txtTgl.setText("");
        cbKelamin.setSelectedIndex(0);
        txtTelepon.setText("");
        txtAlamat.setText("");
        table.clearSelection();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Pasien> data = dao.getAll(currentKeyword);
        for (Pasien p : data) {
            tableModel.addRow(p.toRow());
        }
    }

    private void notifyChange() {
        if (onChange != null) {
            onChange.run();
        }
    }

    private String str(Object o) {
        return o == null ? "" : o.toString();
    }

    private void info(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void error(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    // --------------------------------------------------------- DataModule API
    @Override
    public String getModuleTitle() {
        return "Form Data Pasien";
    }

    @Override
    public int getTotalData() {
        return tableModel.getRowCount();
    }
}
