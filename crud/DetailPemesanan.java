package crud;

import db_koneksi.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur crud detail pemesanan
public class DetailPemesanan {

    // menghitung subtotal berdasarkan jumlah dan harga jasa
    private static int hitungSubtotal(int jumlah, int harga) {

        if (jumlah < 1 || harga < 0) {
            throw new IllegalArgumentException("jumlah atau harga jasa tidak valid");
        }

        long subtotal = (long) jumlah * harga;

        if (subtotal > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("subtotal terlalu besar");
        }

        return (int) subtotal;
    }

    // memperbarui total harga pemesanan berdasarkan seluruh detailnya
    private static void perbaruiTotalHarga(
            Connection conn,
            int idPemesanan) throws SQLException {

        String sql = "update pemesanan set total_harga = "
                   + "(select coalesce(sum(subtotal), 0) "
                   + "from detail_pemesanan where id_pemesanan = ?) "
                   + "where id_pemesanan = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPemesanan);
            ps.setInt(2, idPemesanan);

            ps.executeUpdate();
        }
    }

    // menambahkan data detail pemesanan
    public static boolean tambah(model.DetailPemesanan detail) {

        String sql = "insert into detail_pemesanan "
                   + "(id_pemesanan, id_detail_jasa, jumlah_jasa, "
                   + "harga_jasa, subtotal) values (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection()) {

            conn.setAutoCommit(false);

            try {

                int subtotal = hitungSubtotal(
                        detail.getJumlahJasa(),
                        detail.getHargaJasa()
                );

                try (PreparedStatement ps = conn.prepareStatement(sql)) {

                    ps.setInt(1, detail.getIdPemesanan());
                    ps.setInt(2, detail.getIdDetailJasa());
                    ps.setInt(3, detail.getJumlahJasa());
                    ps.setInt(4, detail.getHargaJasa());
                    ps.setInt(5, subtotal);

                    if (ps.executeUpdate() <= 0) {
                        conn.rollback();
                        return false;
                    }
                }

                // memperbarui total harga pemesanan
                perbaruiTotalHarga(conn, detail.getIdPemesanan());

                conn.commit();
                return true;

            } catch (Exception e) {

                conn.rollback();
                throw e;
            }

        } catch (Exception e) {

            System.out.println(
                    "gagal menambahkan detail pemesanan: " + e.getMessage()
            );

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

            System.out.println(
                    "gagal menampilkan detail pemesanan: " + e.getMessage()
            );
        }

        return daftar;
    }

    // menampilkan detail berdasarkan id pemesanan
    public static List<model.DetailPemesanan> tampilBerdasarkanPemesanan(
            int idPemesanan) {

        List<model.DetailPemesanan> daftar = new ArrayList<>();

        String sql = "select * from detail_pemesanan "
                   + "where id_pemesanan = ? "
                   + "order by id_detail_pemesanan";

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

            System.out.println(
                    "gagal menampilkan detail pemesanan: " + e.getMessage()
            );
        }

        return daftar;
    }

    // mengubah data detail pemesanan
    public static boolean ubah(model.DetailPemesanan detail) {

        String sqlLama = "select id_pemesanan from detail_pemesanan "
                       + "where id_detail_pemesanan = ?";

        String sqlUbah = "update detail_pemesanan set "
                       + "id_pemesanan = ?, id_detail_jasa = ?, "
                       + "jumlah_jasa = ?, harga_jasa = ?, subtotal = ? "
                       + "where id_detail_pemesanan = ?";

        try (Connection conn = DatabaseConnection.getConnection()) {

            conn.setAutoCommit(false);

            try {

                int idPemesananLama;

                // mengambil id pemesanan sebelum data diubah
                try (PreparedStatement ps = conn.prepareStatement(sqlLama)) {

                    ps.setInt(1, detail.getIdDetailPemesanan());

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            conn.rollback();
                            return false;
                        }

                        idPemesananLama = rs.getInt("id_pemesanan");
                    }
                }

                int subtotal = hitungSubtotal(
                        detail.getJumlahJasa(),
                        detail.getHargaJasa()
                );

                // memperbarui data detail pemesanan
                try (PreparedStatement ps = conn.prepareStatement(sqlUbah)) {

                    ps.setInt(1, detail.getIdPemesanan());
                    ps.setInt(2, detail.getIdDetailJasa());
                    ps.setInt(3, detail.getJumlahJasa());
                    ps.setInt(4, detail.getHargaJasa());
                    ps.setInt(5, subtotal);
                    ps.setInt(6, detail.getIdDetailPemesanan());

                    if (ps.executeUpdate() <= 0) {
                        conn.rollback();
                        return false;
                    }
                }

                // memperbarui total pemesanan lama
                perbaruiTotalHarga(conn, idPemesananLama);

                // memperbarui total pemesanan baru jika berbeda
                if (idPemesananLama != detail.getIdPemesanan()) {
                    perbaruiTotalHarga(conn, detail.getIdPemesanan());
                }

                conn.commit();
                return true;

            } catch (Exception e) {

                conn.rollback();
                throw e;
            }

        } catch (Exception e) {

            System.out.println(
                    "gagal mengubah detail pemesanan: " + e.getMessage()
            );

            return false;
        }
    }

    // menghapus data detail pemesanan
    public static boolean hapus(int idDetailPemesanan) {

        String sqlCari = "select id_pemesanan from detail_pemesanan "
                       + "where id_detail_pemesanan = ?";

        String sqlHapus = "delete from detail_pemesanan "
                        + "where id_detail_pemesanan = ?";

        try (Connection conn = DatabaseConnection.getConnection()) {

            conn.setAutoCommit(false);

            try {

                int idPemesanan;

                // mengambil id pemesanan sebelum detail dihapus
                try (PreparedStatement ps = conn.prepareStatement(sqlCari)) {

                    ps.setInt(1, idDetailPemesanan);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            conn.rollback();
                            return false;
                        }

                        idPemesanan = rs.getInt("id_pemesanan");
                    }
                }

                // menghapus detail pemesanan
                try (PreparedStatement ps = conn.prepareStatement(sqlHapus)) {

                    ps.setInt(1, idDetailPemesanan);

                    if (ps.executeUpdate() <= 0) {
                        conn.rollback();
                        return false;
                    }
                }

                // memperbarui total harga setelah detail dihapus
                perbaruiTotalHarga(conn, idPemesanan);

                conn.commit();
                return true;

            } catch (Exception e) {

                conn.rollback();
                throw e;
            }

        } catch (Exception e) {

            System.out.println(
                    "gagal menghapus detail pemesanan: " + e.getMessage()
            );

            return false;
        }
    }
}