package crud;

import db_koneksi.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur crud kategori jasa
public class KategoriJasa {

    // menambahkan data kategori jasa
    public static boolean tambah(model.KategoriJasa kategori) {
        String sql = "insert into kategori_jasa (nama_kategori) values (?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kategori.getNamaKategori());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal menambahkan kategori jasa: " + e.getMessage());
            return false;
        }
    }

    // menampilkan seluruh data kategori jasa
    public static List<model.KategoriJasa> tampil() {
        List<model.KategoriJasa> daftar = new ArrayList<>();
        String sql = "select * from kategori_jasa order by id_kategori_jasa";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                daftar.add(new model.KategoriJasa(
                    rs.getInt("id_kategori_jasa"),
                    rs.getString("nama_kategori")
                ));
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan kategori jasa: " + e.getMessage());
        }

        return daftar;
    }

    // mengubah data kategori jasa
    public static boolean ubah(model.KategoriJasa kategori) {
        String sql = "update kategori_jasa set nama_kategori = ? "
                   + "where id_kategori_jasa = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kategori.getNamaKategori());
            ps.setInt(2, kategori.getIdKategoriJasa());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal mengubah kategori jasa: " + e.getMessage());
            return false;
        }
    }

    // menghapus data kategori jasa
    public static boolean hapus(int idKategoriJasa) {
        String sql = "delete from kategori_jasa where id_kategori_jasa = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idKategoriJasa);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal menghapus kategori jasa: " + e.getMessage());
            return false;
        }
    }
}