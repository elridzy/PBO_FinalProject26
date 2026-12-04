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

// class untuk mengatur operasi crud pemesanan
public class Pemesanan {

    // menambahkan data pemesanan
    public static boolean tambah(model.Pemesanan pemesanan) {
        String sql = "insert into pemesanan "
                + "(id_customer, total_harga, status_pemesanan) "
                + "values (?, ?, ?)";

        try (Connection koneksi = DatabaseConnection.getConnection()) {
            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, pemesanan.getIdCustomer());
                ps.setInt(2, pemesanan.getTotalHarga());
                ps.setString(3, pemesanan.getStatusPemesanan());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menambahkan pemesanan: " + e.getMessage());
            return false;
        }
    }

    // menampilkan seluruh data pemesanan
    public static List<model.Pemesanan> tampil() {
        List<model.Pemesanan> daftarPemesanan = new ArrayList<>();

        String sql = "select * from pemesanan";

        try (Connection koneksi = DatabaseConnection.getConnection()) {
            if (koneksi == null) {
                return daftarPemesanan;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    model.Pemesanan pemesanan = new model.Pemesanan();

                    pemesanan.setIdPemesanan(rs.getInt("id_pemesanan"));
                    pemesanan.setIdCustomer(rs.getInt("id_customer"));
                    pemesanan.setTanggalPemesanan(
                            rs.getTimestamp("tanggal_pemesanan"));
                    pemesanan.setTotalHarga(rs.getInt("total_harga"));
                    pemesanan.setStatusPemesanan(rs.getString("status_pemesanan"));

                    daftarPemesanan.add(pemesanan);
                }
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan pemesanan: " + e.getMessage());
        }

        return daftarPemesanan;
    }

    // mengubah data pemesanan
    public static boolean ubah(model.Pemesanan pemesanan) {
        String sql = "update pemesanan set "
                + "id_customer = ?, total_harga = ?, status_pemesanan = ? "
                + "where id_pemesanan = ?";

        try (Connection koneksi = DatabaseConnection.getConnection()) {
            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, pemesanan.getIdCustomer());
                ps.setInt(2, pemesanan.getTotalHarga());
                ps.setString(3, pemesanan.getStatusPemesanan());
                ps.setInt(4, pemesanan.getIdPemesanan());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal mengubah pemesanan: " + e.getMessage());
            return false;
        }
    }

    // menghapus data pemesanan berdasarkan id
    public static boolean hapus(int idPemesanan) {
        String sql = "delete from pemesanan where id_pemesanan = ?";

        try (Connection koneksi = DatabaseConnection.getConnection()) {
            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, idPemesanan);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menghapus pemesanan: " + e.getMessage());
            return false;
        }
    }
}