package crud;

// mengimpor class database dan model pembayaran
import db_koneksi.DatabaseConnection;
import model.Pembayaran;

// mengimpor library sql dan collection
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur operasi crud pembayaran
public class PembayaranCRUD {

    // menambahkan data pembayaran
    public static boolean tambah(Pembayaran pembayaran) {
        String sql = "insert into pembayaran "
                + "(id_pemesanan, tanggal_pembayaran, jumlah_pembayaran, "
                + "bukti_pembayaran, status_pembayaran) "
                + "values (?, ?, ?, ?, ?)";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, pembayaran.getIdPemesanan());

                if (pembayaran.getTanggalPembayaran() == null) {
                    ps.setNull(2, java.sql.Types.TIMESTAMP);
                } else {
                    ps.setTimestamp(2, pembayaran.getTanggalPembayaran());
                }

                ps.setInt(3, pembayaran.getJumlahPembayaran());
                ps.setString(4, pembayaran.getBuktiPembayaran());
                ps.setString(5, pembayaran.getStatusPembayaran());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menambahkan pembayaran: " + e.getMessage());
            return false;
        }
    }

    // menampilkan seluruh data pembayaran
    public static List<Pembayaran> tampil() {
        List<Pembayaran> daftarPembayaran = new ArrayList<>();

        String sql = "select * from pembayaran";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return daftarPembayaran;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Pembayaran pembayaran = new Pembayaran();

                    pembayaran.setIdPembayaran(rs.getInt("id_pembayaran"));
                    pembayaran.setIdPemesanan(rs.getInt("id_pemesanan"));
                    pembayaran.setTanggalPembayaran(
                            rs.getTimestamp("tanggal_pembayaran"));
                    pembayaran.setJumlahPembayaran(
                            rs.getInt("jumlah_pembayaran"));
                    pembayaran.setBuktiPembayaran(
                            rs.getString("bukti_pembayaran"));
                    pembayaran.setStatusPembayaran(
                            rs.getString("status_pembayaran"));

                    daftarPembayaran.add(pembayaran);
                }
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan pembayaran: " + e.getMessage());
        }

        return daftarPembayaran;
    }

    // mengubah data pembayaran
    public static boolean ubah(Pembayaran pembayaran) {
        String sql = "update pembayaran set "
                + "id_pemesanan = ?, tanggal_pembayaran = ?, "
                + "jumlah_pembayaran = ?, bukti_pembayaran = ?, "
                + "status_pembayaran = ? where id_pembayaran = ?";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, pembayaran.getIdPemesanan());

                if (pembayaran.getTanggalPembayaran() == null) {
                    ps.setNull(2, java.sql.Types.TIMESTAMP);
                } else {
                    ps.setTimestamp(2, pembayaran.getTanggalPembayaran());
                }

                ps.setInt(3, pembayaran.getJumlahPembayaran());
                ps.setString(4, pembayaran.getBuktiPembayaran());
                ps.setString(5, pembayaran.getStatusPembayaran());
                ps.setInt(6, pembayaran.getIdPembayaran());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal mengubah pembayaran: " + e.getMessage());
            return false;
        }
    }

    // menghapus data pembayaran berdasarkan id
    public static boolean hapus(int idPembayaran) {
        String sql = "delete from pembayaran where id_pembayaran = ?";

        try (Connection koneksi = DatabaseConnection.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, idPembayaran);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menghapus pembayaran: " + e.getMessage());
            return false;
        }
    }
}