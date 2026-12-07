package crud;

import db_koneksi.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur crud detail jasa
public class DetailJasa {

    // menambahkan data detail jasa
    public static boolean tambah(model.DetailJasa detail) {
        String sql = "insert into detail_jasa "
                   + "(id_kategori_jasa, id_editor, nama_jasa, harga_jasa) "
                   + "values (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, detail.getIdKategoriJasa());
            ps.setInt(2, detail.getIdEditor());
            ps.setString(3, detail.getNamaJasa());
            ps.setInt(4, detail.getHargaJasa());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal menambahkan detail jasa: " + e.getMessage());
            return false;
        }
    }

    // menampilkan seluruh data detail jasa
    public static List<model.DetailJasa> tampil() {
        List<model.DetailJasa> daftar = new ArrayList<>();
        String sql = "select * from detail_jasa order by id_detail_jasa";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                daftar.add(new model.DetailJasa(
                    rs.getInt("id_detail_jasa"),
                    rs.getInt("id_kategori_jasa"),
                    rs.getInt("id_editor"),
                    rs.getString("nama_jasa"),
                    rs.getInt("harga_jasa")
                ));
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan detail jasa: " + e.getMessage());
        }

        return daftar;
    }

    // mengubah data detail jasa
    public static boolean ubah(model.DetailJasa detail) {
        String sql = "update detail_jasa set id_kategori_jasa = ?, "
                   + "id_editor = ?, nama_jasa = ?, harga_jasa = ? "
                   + "where id_detail_jasa = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, detail.getIdKategoriJasa());
            ps.setInt(2, detail.getIdEditor());
            ps.setString(3, detail.getNamaJasa());
            ps.setInt(4, detail.getHargaJasa());
            ps.setInt(5, detail.getIdDetailJasa());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal mengubah detail jasa: " + e.getMessage());
            return false;
        }
    }

    // menghapus data detail jasa
    public static boolean hapus(int idDetailJasa) {
        String sql = "delete from detail_jasa where id_detail_jasa = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idDetailJasa);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal menghapus detail jasa: " + e.getMessage());
            return false;
        }
    }
}