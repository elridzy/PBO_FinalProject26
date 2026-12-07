package crud;

import db_koneksi.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur crud detail pemesanan
public class DetailPemesanan {

    // menambahkan data detail pemesanan
    public static boolean tambah(model.DetailPemesanan detail) {
        String sql = "insert into detail_pemesanan "
                   + "(id_pemesanan, id_detail_jasa, jumlah_jasa, "
                   + "harga_jasa, subtotal) values (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, detail.getIdPemesanan());
            ps.setInt(2, detail.getIdDetailJasa());
            ps.setInt(3, detail.getJumlahJasa());
            ps.setInt(4, detail.getHargaJasa());
            ps.setInt(5, detail.getSubtotal());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal menambahkan detail pemesanan: " + e.getMessage());
            return false;
        }
    }

    // menampilkan seluruh data detail pemesanan
    public static List<model.DetailPemesanan> tampil() {
        List<model.DetailPemesanan> daftar = new ArrayList<>();
        String sql = "select * from detail_pemesanan "
                   + "order by id_detail_pemesanan";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                daftar.add(new model.DetailPemesanan(
                    rs.getInt("id_detail_pemesanan"),
                    rs.getInt("id_pemesanan"),
                    rs.getInt("id_detail_jasa"),
                    rs.getInt("jumlah_jasa"),
                    rs.getInt("harga_jasa"),
                    rs.getInt("subtotal")
                ));
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan detail pemesanan: " + e.getMessage());
        }

        return daftar;
    }

    // menampilkan detail berdasarkan id pemesanan
    public static List<model.DetailPemesanan> tampilBerdasarkanPemesanan(int idPemesanan) {
        List<model.DetailPemesanan> daftar = new ArrayList<>();
        String sql = "select * from detail_pemesanan "
                   + "where id_pemesanan = ? order by id_detail_pemesanan";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPemesanan);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new model.DetailPemesanan(
                        rs.getInt("id_detail_pemesanan"),
                        rs.getInt("id_pemesanan"),
                        rs.getInt("id_detail_jasa"),
                        rs.getInt("jumlah_jasa"),
                        rs.getInt("harga_jasa"),
                        rs.getInt("subtotal")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan detail pemesanan: " + e.getMessage());
        }

        return daftar;
    }

    // mengubah data detail pemesanan
    public static boolean ubah(model.DetailPemesanan detail) {
        String sql = "update detail_pemesanan set id_pemesanan = ?, "
                   + "id_detail_jasa = ?, jumlah_jasa = ?, harga_jasa = ?, "
                   + "subtotal = ? where id_detail_pemesanan = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, detail.getIdPemesanan());
            ps.setInt(2, detail.getIdDetailJasa());
            ps.setInt(3, detail.getJumlahJasa());
            ps.setInt(4, detail.getHargaJasa());
            ps.setInt(5, detail.getSubtotal());
            ps.setInt(6, detail.getIdDetailPemesanan());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal mengubah detail pemesanan: " + e.getMessage());
            return false;
        }
    }

    // menghapus data detail pemesanan
    public static boolean hapus(int idDetailPemesanan) {
        String sql = "delete from detail_pemesanan "
                   + "where id_detail_pemesanan = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idDetailPemesanan);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal menghapus detail pemesanan: " + e.getMessage());
            return false;
        }
    }
}