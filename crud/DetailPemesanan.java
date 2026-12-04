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

// class untuk mengatur operasi crud detail pemesanan
public class DetailPemesanan {

    // menambahkan data detail pemesanan
    public static boolean tambah(model.DetailPemesanan detailPemesanan) {
        String sql = "insert into detail_pemesanan "
                + "(id_pemesanan, id_detail_jasa, harga_jasa, subtotal) "
                + "values (?, ?, ?, ?)";

        try (Connection koneksi = DatabaseConnection.getConnection()) {
            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, detailPemesanan.getIdPemesanan());
                ps.setInt(2, detailPemesanan.getIdDetailJasa());
                ps.setInt(3, detailPemesanan.getHargaJasa());
                ps.setInt(4, detailPemesanan.getSubtotal());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menambahkan detail pemesanan: " + e.getMessage());
            return false;
        }
    }

    // menampilkan seluruh data detail pemesanan
    public static List<model.DetailPemesanan> tampil() {
        List<model.DetailPemesanan> daftarDetailPemesanan = new ArrayList<>();

        String sql = "select * from detail_pemesanan";

        try (Connection koneksi = DatabaseConnection.getConnection()) {
            if (koneksi == null) {
                return daftarDetailPemesanan;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    model.DetailPemesanan detailPemesanan =
                            new model.DetailPemesanan();

                    detailPemesanan.setIdDetailPemesanan(
                            rs.getInt("id_detail_pemesanan"));
                    detailPemesanan.setIdPemesanan(
                            rs.getInt("id_pemesanan"));
                    detailPemesanan.setIdDetailJasa(
                            rs.getInt("id_detail_jasa"));
                    detailPemesanan.setHargaJasa(
                            rs.getInt("harga_jasa"));
                    detailPemesanan.setSubtotal(
                            rs.getInt("subtotal"));

                    daftarDetailPemesanan.add(detailPemesanan);
                }
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan detail pemesanan: " + e.getMessage());
        }

        return daftarDetailPemesanan;
    }

    // mengubah data detail pemesanan
    public static boolean ubah(model.DetailPemesanan detailPemesanan) {
        String sql = "update detail_pemesanan set "
                + "id_pemesanan = ?, id_detail_jasa = ?, "
                + "harga_jasa = ?, subtotal = ? "
                + "where id_detail_pemesanan = ?";

        try (Connection koneksi = DatabaseConnection.getConnection()) {
            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, detailPemesanan.getIdPemesanan());
                ps.setInt(2, detailPemesanan.getIdDetailJasa());
                ps.setInt(3, detailPemesanan.getHargaJasa());
                ps.setInt(4, detailPemesanan.getSubtotal());
                ps.setInt(5, detailPemesanan.getIdDetailPemesanan());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal mengubah detail pemesanan: " + e.getMessage());
            return false;
        }
    }

    // menghapus detail pemesanan berdasarkan id
    public static boolean hapus(int idDetailPemesanan) {
        String sql = "delete from detail_pemesanan "
                + "where id_detail_pemesanan = ?";

        try (Connection koneksi = DatabaseConnection.getConnection()) {
            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, idDetailPemesanan);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menghapus detail pemesanan: " + e.getMessage());
            return false;
        }
    }
}