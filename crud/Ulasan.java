package crud;

// mengimpor class database
import db_koneksi.DatabaseConnection;

// mengimpor library sql dan collection
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur operasi crud ulasan
public class Ulasan {

    // menambahkan data ulasan
    public static boolean tambah(model.Ulasan ulasan) {
        String sql = "insert into ulasan "
                + "(id_pemesanan, rating, komentar) "
                + "values (?, ?, ?)";

        try (Connection koneksi = DatabaseConnection.getConnection()) {
            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, ulasan.getIdPemesanan());
                ps.setInt(2, ulasan.getRating());
                ps.setString(3, ulasan.getKomentar());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menambahkan ulasan: " + e.getMessage());
            return false;
        }
    }

    // menampilkan seluruh data ulasan
    public static List<model.Ulasan> tampil() {
        List<model.Ulasan> daftarUlasan = new ArrayList<>();

        String sql = "select * from ulasan";

        try (Connection koneksi = DatabaseConnection.getConnection()) {
            if (koneksi == null) {
                return daftarUlasan;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    model.Ulasan ulasan = new model.Ulasan();

                    ulasan.setIdUlasan(rs.getInt("id_ulasan"));
                    ulasan.setIdPemesanan(rs.getInt("id_pemesanan"));
                    ulasan.setRating(rs.getInt("rating"));
                    ulasan.setKomentar(rs.getString("komentar"));
                    ulasan.setTanggalUlasan(rs.getTimestamp("tanggal_ulasan"));

                    daftarUlasan.add(ulasan);
                }
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan ulasan: " + e.getMessage());
        }

        return daftarUlasan;
    }

    // mengubah data ulasan
    public static boolean ubah(model.Ulasan ulasan) {
        String sql = "update ulasan set "
                + "id_pemesanan = ?, rating = ?, komentar = ? "
                + "where id_ulasan = ?";

        try (Connection koneksi = DatabaseConnection.getConnection()) {
            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, ulasan.getIdPemesanan());
                ps.setInt(2, ulasan.getRating());
                ps.setString(3, ulasan.getKomentar());
                ps.setInt(4, ulasan.getIdUlasan());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal mengubah ulasan: " + e.getMessage());
            return false;
        }
    }

    // menghapus data ulasan berdasarkan id
    public static boolean hapus(int idUlasan) {
        String sql = "delete from ulasan where id_ulasan = ?";

        try (Connection koneksi = DatabaseConnection.getConnection()) {
            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, idUlasan);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menghapus ulasan: " + e.getMessage());
            return false;
        }
    }
}