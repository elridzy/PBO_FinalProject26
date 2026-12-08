package crud;

import db_koneksi.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur crud pemesanan
public class Pemesanan {

    // menambahkan data pemesanan dan mengambil id yang terbentuk
    public static int tambahDanAmbilId(model.Pemesanan pemesanan) {

        String sql = "insert into pemesanan "
                   + "(id_customer, total_harga, status_pemesanan) "
                   + "values (?, 0, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, pemesanan.getIdCustomer());
            ps.setString(2, pemesanan.getStatusPemesanan());

            int hasil = ps.executeUpdate();

            if (hasil > 0) {

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "gagal menambahkan pemesanan: " + e.getMessage()
            );
        }

        return 0;
    }

    // menambahkan data pemesanan
    public static boolean tambah(model.Pemesanan pemesanan) {
        return tambahDanAmbilId(pemesanan) > 0;
    }

    // menampilkan seluruh data pemesanan
    public static List<model.Pemesanan> tampil() {

        List<model.Pemesanan> daftar = new ArrayList<>();

        String sql = "select * from pemesanan order by id_pemesanan";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                daftar.add(new model.Pemesanan(
                        rs.getInt("id_pemesanan"),
                        rs.getInt("id_customer"),
                        rs.getInt("total_harga"),
                        rs.getString("status_pemesanan")
                ));
            }

        } catch (SQLException e) {

            System.out.println(
                    "gagal menampilkan pemesanan: " + e.getMessage()
            );
        }

        return daftar;
    }

    // mengubah data pemesanan tanpa mengubah total harga
    public static boolean ubah(model.Pemesanan pemesanan) {

        String sql = "update pemesanan set id_customer = ?, "
                   + "status_pemesanan = ? where id_pemesanan = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pemesanan.getIdCustomer());
            ps.setString(2, pemesanan.getStatusPemesanan());
            ps.setInt(3, pemesanan.getIdPemesanan());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println(
                    "gagal mengubah pemesanan: " + e.getMessage()
            );

            return false;
        }
    }

    // menghapus data pemesanan
    public static boolean hapus(int idPemesanan) {

        String sql = "delete from pemesanan where id_pemesanan = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPemesanan);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println(
                    "gagal menghapus pemesanan: " + e.getMessage()
            );

            return false;
        }
    }
}