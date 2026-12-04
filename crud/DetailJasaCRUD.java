package crud;

// mengimpor class database dan model detail jasa
import db_koneksi.DatabaseConnection;
import model.DetailJasa;

// mengimpor library sql dan collection
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur operasi crud detail jasa
public class DetailJasaCRUD {

    // menambahkan data detail jasa
    public static boolean tambah(DetailJasa detailJasa) {
        String sql = "insert into detail_jasa "
                + "(id_kategori_jasa, id_editor, gambar_portofolio, "
                + "nama_jasa, deskripsi_jasa, harga_jasa) "
                + "values (?, ?, ?, ?, ?, ?)";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, detailJasa.getIdKategoriJasa());
                ps.setInt(2, detailJasa.getIdEditor());
                ps.setString(3, detailJasa.getGambarPortofolio());
                ps.setString(4, detailJasa.getNamaJasa());
                ps.setString(5, detailJasa.getDeskripsiJasa());
                ps.setInt(6, detailJasa.getHargaJasa());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menambahkan detail jasa: " + e.getMessage());
            return false;
        }
    }

    // menampilkan seluruh data detail jasa
    public static List<DetailJasa> tampil() {
        List<DetailJasa> daftarDetailJasa = new ArrayList<>();

        String sql = "select * from detail_jasa";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return daftarDetailJasa;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    DetailJasa detailJasa = new DetailJasa();

                    detailJasa.setIdDetailJasa(rs.getInt("id_detail_jasa"));
                    detailJasa.setIdKategoriJasa(rs.getInt("id_kategori_jasa"));
                    detailJasa.setIdEditor(rs.getInt("id_editor"));
                    detailJasa.setGambarPortofolio(rs.getString("gambar_portofolio"));
                    detailJasa.setNamaJasa(rs.getString("nama_jasa"));
                    detailJasa.setDeskripsiJasa(rs.getString("deskripsi_jasa"));
                    detailJasa.setHargaJasa(rs.getInt("harga_jasa"));
                    detailJasa.setTanggalUpload(rs.getDate("tanggal_upload"));

                    daftarDetailJasa.add(detailJasa);
                }
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan detail jasa: " + e.getMessage());
        }

        return daftarDetailJasa;
    }

    // mengubah data detail jasa
    public static boolean ubah(DetailJasa detailJasa) {
        String sql = "update detail_jasa set "
                + "id_kategori_jasa = ?, id_editor = ?, gambar_portofolio = ?, "
                + "nama_jasa = ?, deskripsi_jasa = ?, harga_jasa = ? "
                + "where id_detail_jasa = ?";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, detailJasa.getIdKategoriJasa());
                ps.setInt(2, detailJasa.getIdEditor());
                ps.setString(3, detailJasa.getGambarPortofolio());
                ps.setString(4, detailJasa.getNamaJasa());
                ps.setString(5, detailJasa.getDeskripsiJasa());
                ps.setInt(6, detailJasa.getHargaJasa());
                ps.setInt(7, detailJasa.getIdDetailJasa());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal mengubah detail jasa: " + e.getMessage());
            return false;
        }
    }

    // menghapus detail jasa berdasarkan id
    public static boolean hapus(int idDetailJasa) {
        String sql = "delete from detail_jasa where id_detail_jasa = ?";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, idDetailJasa);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menghapus detail jasa: " + e.getMessage());
            return false;
        }
    }
}