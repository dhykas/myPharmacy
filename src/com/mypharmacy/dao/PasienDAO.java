package com.mypharmacy.dao;

import com.mypharmacy.model.Pasien;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object untuk tabel pasien.
 *
 * Jika MySQL terhubung -> operasi dilakukan lewat SQL.
 * Jika tidak           -> operasi dilakukan pada daftar di memori (data contoh),
 *                          sehingga aplikasi tetap dapat didemokan tanpa setup DB.
 */
public class PasienDAO {

    private final boolean useDb;
    private final List<Pasien> memory = new ArrayList<>();

    public PasienDAO() {
        useDb = DatabaseConnection.isConnected();
        if (useDb) {
            createTableIfNeeded();
            if (countDb() == 0) {
                seedData(true);
            }
        } else {
            seedData(false);
        }
    }

    public boolean isUsingDatabase() {
        return useDb;
    }

    // ------------------------------------------------------------------ seed
    private void seedData(boolean toDb) {
        List<Pasien> contoh = new ArrayList<>();
        contoh.add(new Pasien("P-021", "Siti Aminah", "12/03/1990", "Perempuan", "081234567890", "Jl. Mawar No.5"));
        contoh.add(new Pasien("P-022", "Budi Santoso", "05/07/1985", "Laki-laki", "089876543210", "Jl. Melati No.2"));
        contoh.add(new Pasien("P-023", "Rina Dewi", "22/11/1998", "Perempuan", "082345678901", "Jl. Anggrek No.8"));
        if (toDb) {
            for (Pasien p : contoh) {
                insertDb(p);
            }
        } else {
            memory.addAll(contoh);
        }
    }

    // ----------------------------------------------------------------- query
    public List<Pasien> getAll() {
        return getAll(null);
    }

    public List<Pasien> getAll(String keyword) {
        if (useDb) {
            return getAllDb(keyword);
        }
        List<Pasien> hasil = new ArrayList<>();
        for (Pasien p : memory) {
            if (matches(p, keyword)) {
                hasil.add(p);
            }
        }
        return hasil;
    }

    private boolean matches(Pasien p, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return true;
        }
        String k = keyword.toLowerCase();
        return safe(p.getId()).toLowerCase().contains(k)
                || safe(p.getNama()).toLowerCase().contains(k)
                || safe(p.getTelepon()).toLowerCase().contains(k)
                || safe(p.getAlamat()).toLowerCase().contains(k);
    }

    private String safe(String s) {
        return s == null ? "" : s;
    }

    /** Menghasilkan ID otomatis berikutnya, contoh: P-024. */
    public String nextId() {
        int max = 0;
        for (Pasien p : getAll()) {
            String id = p.getId();
            if (id != null && id.startsWith("P-")) {
                try {
                    max = Math.max(max, Integer.parseInt(id.substring(2)));
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return String.format("P-%03d", max + 1);
    }

    // ------------------------------------------------------------- modifiers
    public boolean save(Pasien p) {
        if (useDb) {
            return insertDb(p);
        }
        memory.add(p);
        return true;
    }

    public boolean update(Pasien p) {
        if (useDb) {
            return updateDb(p);
        }
        for (int i = 0; i < memory.size(); i++) {
            if (memory.get(i).getId().equals(p.getId())) {
                memory.set(i, p);
                return true;
            }
        }
        return false;
    }

    public boolean delete(String id) {
        if (useDb) {
            return deleteDb(id);
        }
        return memory.removeIf(x -> x.getId().equals(id));
    }

    // ===================================================== implementasi MySQL
    private void createTableIfNeeded() {
        String sql = "CREATE TABLE IF NOT EXISTS pasien ("
                + "id VARCHAR(10) PRIMARY KEY,"
                + "nama VARCHAR(100) NOT NULL,"
                + "tgl_lahir VARCHAR(20),"
                + "jenis_kelamin VARCHAR(15),"
                + "telepon VARCHAR(20),"
                + "alamat VARCHAR(255))";
        Connection c = DatabaseConnection.getConnection();
        if (c == null) {
            return;
        }
        try (Statement st = c.createStatement()) {
            st.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println("[PasienDAO] Gagal membuat tabel: " + e.getMessage());
        }
    }

    private int countDb() {
        Connection c = DatabaseConnection.getConnection();
        if (c == null) {
            return 0;
        }
        try (Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM pasien")) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException ignored) {
        }
        return 0;
    }

    private List<Pasien> getAllDb(String keyword) {
        List<Pasien> hasil = new ArrayList<>();
        Connection c = DatabaseConnection.getConnection();
        if (c == null) {
            return hasil;
        }
        String sql = "SELECT id,nama,tgl_lahir,jenis_kelamin,telepon,alamat FROM pasien";
        boolean filter = keyword != null && !keyword.trim().isEmpty();
        if (filter) {
            sql += " WHERE id LIKE ? OR nama LIKE ? OR telepon LIKE ? OR alamat LIKE ?";
        }
        sql += " ORDER BY id";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            if (filter) {
                String like = "%" + keyword.trim() + "%";
                for (int i = 1; i <= 4; i++) {
                    ps.setString(i, like);
                }
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(new Pasien(
                            rs.getString("id"),
                            rs.getString("nama"),
                            rs.getString("tgl_lahir"),
                            rs.getString("jenis_kelamin"),
                            rs.getString("telepon"),
                            rs.getString("alamat")));
                }
            }
        } catch (SQLException e) {
            System.out.println("[PasienDAO] getAll error: " + e.getMessage());
        }
        return hasil;
    }

    private boolean insertDb(Pasien p) {
        Connection c = DatabaseConnection.getConnection();
        if (c == null) {
            return false;
        }
        String sql = "INSERT INTO pasien (id,nama,tgl_lahir,jenis_kelamin,telepon,alamat) "
                + "VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            bind(ps, p);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("[PasienDAO] insert error: " + e.getMessage());
            return false;
        }
    }

    private boolean updateDb(Pasien p) {
        Connection c = DatabaseConnection.getConnection();
        if (c == null) {
            return false;
        }
        String sql = "UPDATE pasien SET nama=?,tgl_lahir=?,jenis_kelamin=?,telepon=?,alamat=? "
                + "WHERE id=?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNama());
            ps.setString(2, p.getTglLahir());
            ps.setString(3, p.getJenisKelamin());
            ps.setString(4, p.getTelepon());
            ps.setString(5, p.getAlamat());
            ps.setString(6, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("[PasienDAO] update error: " + e.getMessage());
            return false;
        }
    }

    private boolean deleteDb(String id) {
        Connection c = DatabaseConnection.getConnection();
        if (c == null) {
            return false;
        }
        try (PreparedStatement ps = c.prepareStatement("DELETE FROM pasien WHERE id=?")) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("[PasienDAO] delete error: " + e.getMessage());
            return false;
        }
    }

    private void bind(PreparedStatement ps, Pasien p) throws SQLException {
        ps.setString(1, p.getId());
        ps.setString(2, p.getNama());
        ps.setString(3, p.getTglLahir());
        ps.setString(4, p.getJenisKelamin());
        ps.setString(5, p.getTelepon());
        ps.setString(6, p.getAlamat());
    }
}
