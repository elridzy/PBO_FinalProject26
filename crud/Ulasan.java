package crud;

import db_koneksi.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur crud ulasan
public class Ulasan {

    // menambahkan data ulasan
    public static boolean tambah(model.Ulasan ulasan) {
        String sql = "insert into ulasan "
                   + "(id_detail_pemesanan, rating, komentar) "
                   + "values (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ulasan.getIdDetailPemesanan());
            ps.setInt(2, ulasan.getRating());
            ps.setString(3, ulasan.getKomentar());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal menambahkan ulasan: " + e.getMessage());
            return false;
        }
    }

    // menampilkan seluruh data ulasan
    public static List<model.Ulasan> tampil() {
        List<model.Ulasan> daftar = new ArrayList<>();
        String sql = "select * from ulasan order by id_ulasan";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                daftar.add(new model.Ulasan(
                    rs.getInt("id_ulasan"),
                    rs.getInt("id_detail_pemesanan"),
                    rs.getInt("rating"),
                    rs.getString("komentar")
                ));
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan ulasan: " + e.getMessage());
        }

        return daftar;
    }

    // mengubah data ulasan
    public static boolean ubah(model.Ulasan ulasan) {
        String sql = "update ulasan set id_detail_pemesanan = ?, "
                   + "rating = ?, komentar = ? where id_ulasan = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ulasan.getIdDetailPemesanan());
            ps.setInt(2, ulasan.getRating());
            ps.setString(3, ulasan.getKomentar());
            ps.setInt(4, ulasan.getIdUlasan());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal mengubah ulasan: " + e.getMessage());
            return false;
        }
    }

    // menghapus data ulasan
    public static boolean hapus(int idUlasan) {
        String sql = "delete from ulasan where id_ulasan = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUlasan);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal menghapus ulasan: " + e.getMessage());
            return false;
        }
    }
}