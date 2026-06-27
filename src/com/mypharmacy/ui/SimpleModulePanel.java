package com.mypharmacy.ui;

import com.mypharmacy.util.UITheme;

import javax.swing.BorderFactory;
import javax.swing.JButton;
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
import java.awt.Font;

/**
 * Kerangka umum untuk modul-modul sederhana (Resep, Pembayaran, Booking).
 * Menyediakan: bar judul, form (diisi subclass), tombol Simpan/Edit/Hapus/Batal,
 * dan tabel daftar. Data disimpan langsung di TableModel (di memori).
 */
public abstract class SimpleModulePanel extends JPanel implements DataModule {

    protected final Runnable onChange;
    protected final DefaultTableModel model;
    protected final JTable table;
    protected final JTextField txtId = new JTextField(10);

    protected SimpleModulePanel(Runnable onChange) {
        this.onChange = onChange;
        setLayout(new BorderLayout());
        setBackground(UITheme.BG);

        model = new DefaultTableModel(columns(), 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        table = new JTable(model);

        txtId.setEditable(false);
        txtId.setFont(UITheme.FONT_FIELD);
        txtId.setBorder(UITheme.fieldBorder());
        txtId.setBackground(new Color(0xF0F0F0));
        UITheme.fixedHeight(txtId, 30);
    }

    /**
     * Membangun UI. WAJIB dipanggil subclass di akhir konstruktornya,
     * setelah seluruh field subclass terinisialisasi (mencegah NPE
     * akibat pemanggilan method ter-override dari konstruktor super).
     */
    protected final void init() {
        add(buildInputSection(), BorderLayout.NORTH);
        add(buildListSection(), BorderLayout.CENTER);

        styleTable();
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                loadRow(table.getSelectedRow());
            }
        });

        seed();
        resetForm();
    }

    // ----- yang wajib diisi subclass -----
    protected abstract String[] columns();

    protected abstract String inputTitle();

    protected abstract String listTitle();

    protected abstract String idPrefix();

    /** Membangun area form (gunakan {@link #txtId} untuk kolom ID). */
    protected abstract JComponent buildForm();

    /** Bangun satu baris dari isian form; kembalikan null bila tidak valid. */
    protected abstract Object[] buildRow();

    /** Kosongkan field selain ID. */
    protected abstract void clearFields();

    /** Isi field dari baris tabel terpilih. */
    protected abstract void loadRow(int rowIndex);

    /** Tambah data contoh awal. */
    protected abstract void seed();

    @Override
    public abstract String getModuleTitle();

    // ----- kerangka umum -----
    private JComponent buildInputSection() {
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(UITheme.PANEL_BG);
        container.setBorder(BorderFactory.createEmptyBorder(8, 10, 4, 10));

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setBackground(UITheme.PANEL_BG);
        wrap.setBorder(BorderFactory.createLineBorder(UITheme.FIELD_BORDER, 1));
        wrap.add(UITheme.sectionHeader(inputTitle()), BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout());
        body.setBackground(UITheme.PANEL_BG);
        body.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        body.add(buildForm(), BorderLayout.CENTER);
        body.add(buildButtons(), BorderLayout.SOUTH);

        wrap.add(body, BorderLayout.CENTER);
        container.add(wrap, BorderLayout.CENTER);
        return container;
    }

    private JPanel buildButtons() {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setBorder(BorderFactory.createEmptyBorder(12, 0, 0, 0));
        JButton bSimpan = UITheme.button("Simpan", false);
        JButton bEdit = UITheme.button("Edit", false);
        JButton bHapus = UITheme.button("Hapus", true);
        JButton bBatal = UITheme.button("Batal", false);

        bSimpan.addActionListener(e -> doSimpan());
        bEdit.addActionListener(e -> doEdit());
        bHapus.addActionListener(e -> doHapus());
        bBatal.addActionListener(e -> resetForm());

        p.add(bSimpan);
        p.add(bEdit);
        p.add(bHapus);
        p.add(bBatal);
        return p;
    }

    private JComponent buildListSection() {
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(UITheme.PANEL_BG);
        container.setBorder(BorderFactory.createEmptyBorder(4, 10, 10, 10));

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setBorder(BorderFactory.createLineBorder(UITheme.FIELD_BORDER, 1));
        wrap.add(UITheme.sectionHeader(listTitle()), BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        wrap.add(scroll, BorderLayout.CENTER);

        container.add(wrap, BorderLayout.CENTER);
        return container;
    }

    private void styleTable() {
        table.setRowHeight(24);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setGridColor(new Color(0xE0E0E0));
        table.setSelectionBackground(UITheme.TABLE_SELECT);
        table.setSelectionForeground(Color.WHITE);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(0, 28));
        DefaultTableCellRenderer hr = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean s,
                                                           boolean f, int r, int c) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(t, v, s, f, r, c);
                l.setBackground(UITheme.TABLE_HEADER);
                l.setForeground(Color.WHITE);
                l.setFont(new Font("Segoe UI", Font.BOLD, 13));
                l.setOpaque(true);
                l.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
                return l;
            }
        };
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setHeaderRenderer(hr);
        }
    }

    // ----- aksi -----
    private void doSimpan() {
        Object[] row = buildRow();
        if (row == null) {
            return;
        }
        model.addRow(row);
        info("Data berhasil disimpan.");
        resetForm();
        notifyChange();
    }

    private void doEdit() {
        int sel = table.getSelectedRow();
        if (sel < 0) {
            warn("Pilih dulu baris yang ingin diubah.");
            return;
        }
        Object[] row = buildRow();
        if (row == null) {
            return;
        }
        for (int c = 0; c < row.length; c++) {
            model.setValueAt(row[c], sel, c);
        }
        info("Data berhasil diperbarui.");
        resetForm();
        notifyChange();
    }

    private void doHapus() {
        int sel = table.getSelectedRow();
        if (sel < 0) {
            warn("Pilih dulu baris yang ingin dihapus.");
            return;
        }
        int konf = JOptionPane.showConfirmDialog(this, "Hapus data terpilih?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (konf == JOptionPane.YES_OPTION) {
            model.removeRow(sel);
            resetForm();
            notifyChange();
        }
    }

    protected void resetForm() {
        txtId.setText(nextId());
        clearFields();
        table.clearSelection();
    }

    protected String nextId() {
        int max = 0;
        String prefix = idPrefix() + "-";
        for (int r = 0; r < model.getRowCount(); r++) {
            String id = String.valueOf(model.getValueAt(r, 0));
            if (id.startsWith(prefix)) {
                try {
                    max = Math.max(max, Integer.parseInt(id.substring(prefix.length())));
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return String.format("%s-%03d", idPrefix(), max + 1);
    }

    private void notifyChange() {
        if (onChange != null) {
            onChange.run();
        }
    }

    protected void info(String m) {
        JOptionPane.showMessageDialog(this, m, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    protected void warn(String m) {
        JOptionPane.showMessageDialog(this, m, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    @Override
    public int getTotalData() {
        return model.getRowCount();
    }
}
