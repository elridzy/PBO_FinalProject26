package crud;

// mengimpor class database dan model kategori jasa
import db_koneksi.DatabaseConnection;
import model.KategoriJasa;

// mengimpor library sql dan collection
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur operasi crud kategori jasa
public class KategoriJasaCRUD {

    // menambahkan data kategori jasa
    public static boolean tambah(KategoriJasa kategoriJasa) {
        String sql = "insert into kategori_jasa (nama_kategori) values (?)";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setString(1, kategoriJasa.getNamaKategori());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menambahkan kategori jasa: " + e.getMessage());
            return false;
        }
    }

    // menampilkan seluruh data kategori jasa
    public static List<KategoriJasa> tampil() {
        List<KategoriJasa> daftarKategori = new ArrayList<>();

        String sql = "select * from kategori_jasa";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return daftarKategori;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    KategoriJasa kategoriJasa = new KategoriJasa();

                    kategoriJasa.setIdKategoriJasa(rs.getInt("id_kategori_jasa"));
                    kategoriJasa.setNamaKategori(rs.getString("nama_kategori"));

                    daftarKategori.add(kategoriJasa);
                }
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan kategori jasa: " + e.getMessage());
        }

        return daftarKategori;
    }

    // mengubah nama kategori jasa
    public static boolean ubah(KategoriJasa kategoriJasa) {
        String sql = "update kategori_jasa set nama_kategori = ? "
                + "where id_kategori_jasa = ?";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setString(1, kategoriJasa.getNamaKategori());
                ps.setInt(2, kategoriJasa.getIdKategoriJasa());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal mengubah kategori jasa: " + e.getMessage());
            return false;
        }
    }

    // menghapus kategori jasa berdasarkan id
    public static boolean hapus(int idKategoriJasa) {
        String sql = "delete from kategori_jasa where id_kategori_jasa = ?";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, idKategoriJasa);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menghapus kategori jasa: " + e.getMessage());
            return false;
        }
    }
}