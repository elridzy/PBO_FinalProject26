package crud;

import db_koneksi.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur crud pembayaran
public class Pembayaran {

    // menambahkan data pembayaran
    public static boolean tambah(model.Pembayaran pembayaran) {
        String sql = "insert into pembayaran "
                   + "(id_pemesanan, jumlah_pembayaran, status_pembayaran) "
                   + "values (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pembayaran.getIdPemesanan());
            ps.setInt(2, pembayaran.getJumlahPembayaran());
            ps.setString(3, pembayaran.getStatusPembayaran());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal menambahkan pembayaran: " + e.getMessage());
            return false;
        }
    }

    // menampilkan seluruh data pembayaran
    public static List<model.Pembayaran> tampil() {
        List<model.Pembayaran> daftar = new ArrayList<>();
        String sql = "select * from pembayaran order by id_pembayaran";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                daftar.add(new model.Pembayaran(
                    rs.getInt("id_pembayaran"),
                    rs.getInt("id_pemesanan"),
                    rs.getInt("jumlah_pembayaran"),
                    rs.getString("status_pembayaran")
                ));
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan pembayaran: " + e.getMessage());
        }

        return daftar;
    }

    // mengubah data pembayaran
    public static boolean ubah(model.Pembayaran pembayaran) {
        String sql = "update pembayaran set id_pemesanan = ?, "
                   + "jumlah_pembayaran = ?, status_pembayaran = ? "
                   + "where id_pembayaran = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pembayaran.getIdPemesanan());
            ps.setInt(2, pembayaran.getJumlahPembayaran());
            ps.setString(3, pembayaran.getStatusPembayaran());
            ps.setInt(4, pembayaran.getIdPembayaran());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal mengubah pembayaran: " + e.getMessage());
            return false;
        }
    }

    // menghapus data pembayaran
    public static boolean hapus(int idPembayaran) {
        String sql = "delete from pembayaran where id_pembayaran = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPembayaran);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal menghapus pembayaran: " + e.getMessage());
            return false;
        }
    }
}