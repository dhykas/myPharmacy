package com.mypharmacy.ui;

import com.mypharmacy.dao.DatabaseConnection;
import com.mypharmacy.util.UITheme;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

/**
 * Jendela utama aplikasi myPharmacy.
 * Menyimpan menu bar, area konten (CardLayout) berisi tiap modul,
 * dan status bar di bagian bawah.
 */
public class MainFrame extends JFrame {

    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);

    private final JLabel lblTotal = new JLabel("Total data: 0");
    private final JLabel lblKoneksi = new JLabel();
    private final JLabel lblVersi = new JLabel("myPharmacy v1.0", SwingConstants.RIGHT);

    private final DataPasienPanel pasienPanel;
    private final ResepObatPanel resepPanel;
    private final PembayaranPanel pembayaranPanel;
    private final BookingDokterPanel bookingPanel;

    private DataModule active;

    public MainFrame() {
        setTitle("myPharmacy - Form Data Pasien");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 620);
        setMinimumSize(new Dimension(700, 560));
        setLocationRelativeTo(null);

        Runnable refresh = this::refreshStatus;
        pasienPanel = new DataPasienPanel(refresh);
        resepPanel = new ResepObatPanel(refresh);
        pembayaranPanel = new PembayaranPanel(refresh);
        bookingPanel = new BookingDokterPanel(refresh);

        content.add(pasienPanel, "pasien");
        content.add(resepPanel, "resep");
        content.add(pembayaranPanel, "pembayaran");
        content.add(bookingPanel, "booking");

        setJMenuBar(buildMenuBar());
        add(content, BorderLayout.CENTER);
        add(buildStatusBar(), BorderLayout.SOUTH);

        active = pasienPanel;
        showCard("pasien", pasienPanel);
    }

    private JMenuBar buildMenuBar() {
        JMenuBar bar = new JMenuBar();

        JMenu file = new JMenu("File");
        JMenuItem keluar = new JMenuItem("Keluar");
        keluar.addActionListener(e -> System.exit(0));
        file.add(keluar);

        JMenu mPasien = new JMenu("Data Pasien");
        JMenuItem iPasien = new JMenuItem("Buka Form Data Pasien");
        iPasien.addActionListener(e -> showCard("pasien", pasienPanel));
        mPasien.add(iPasien);

        JMenu mResep = new JMenu("Resep Obat");
        JMenuItem iResep = new JMenuItem("Buka Form Resep Obat");
        iResep.addActionListener(e -> showCard("resep", resepPanel));
        mResep.add(iResep);

        JMenu mBayar = new JMenu("Pembayaran");
        JMenuItem iBayar = new JMenuItem("Buka Form Pembayaran");
        iBayar.addActionListener(e -> showCard("pembayaran", pembayaranPanel));
        mBayar.add(iBayar);

        JMenu mBooking = new JMenu("Booking Dokter");
        JMenuItem iBooking = new JMenuItem("Buka Form Booking Dokter");
        iBooking.addActionListener(e -> showCard("booking", bookingPanel));
        mBooking.add(iBooking);

        JMenu help = new JMenu("Help");
        JMenuItem tentang = new JMenuItem("Tentang myPharmacy");
        tentang.addActionListener(e -> showAbout());
        help.add(tentang);

        bar.add(file);
        bar.add(mPasien);
        bar.add(mResep);
        bar.add(mBayar);
        bar.add(mBooking);
        bar.add(help);
        return bar;
    }

    private JPanel buildStatusBar() {
        JPanel bar = new JPanel(new GridLayout(1, 3));
        bar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(0xCCCCCC)),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        bar.setBackground(new Color(0xECECEC));

        Font f = new Font("Segoe UI", Font.PLAIN, 12);
        lblTotal.setFont(f);
        lblKoneksi.setFont(f);
        lblVersi.setFont(f);
        lblKoneksi.setHorizontalAlignment(SwingConstants.CENTER);

        boolean db = DatabaseConnection.isConnected();
        lblKoneksi.setText(db ? "Terhubung ke MySQL" : "Mode Lokal (tanpa MySQL)");
        lblKoneksi.setForeground(db ? new Color(0x1B7A34) : new Color(0x8A6D00));

        bar.add(lblTotal);
        bar.add(lblKoneksi);
        bar.add(lblVersi);
        return bar;
    }

    private void showCard(String name, DataModule module) {
        active = module;
        cards.show(content, name);
        setTitle("myPharmacy - " + module.getModuleTitle());
        refreshStatus();
    }

    /** Memperbarui label "Total data" sesuai modul yang aktif. */
    public void refreshStatus() {
        if (active != null) {
            lblTotal.setText("Total data: " + active.getTotalData());
        }
    }

    private void showAbout() {
        JOptionPane.showMessageDialog(this,
                "myPharmacy v1.0\n"
                + "Aplikasi Manajemen Apotek / Klinik\n\n"
                + "Modul: Data Pasien, Resep Obat, Pembayaran, Booking Dokter\n"
                + "Dibangun dengan Java Swing (NetBeans) + MySQL (opsional).",
                "Tentang myPharmacy", JOptionPane.INFORMATION_MESSAGE);
    }
}
