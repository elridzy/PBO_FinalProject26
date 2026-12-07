package crud;

import db_koneksi.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur crud customer
public class Customer {

    // menambahkan data customer
    public static boolean tambah(model.Customer customer) {
        String sql = "insert into customer (nama_customer, no_wa) values (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, customer.getNamaCustomer());
                ps.setString(2, customer.getNoWa());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menambahkan customer: " + e.getMessage());
            return false;
        }
    }

    // menampilkan seluruh data customer
    public static List<model.Customer> tampil() {
        List<model.Customer> daftar = new ArrayList<>();
        String sql = "select * from customer order by id_customer";

        try (Connection conn = DatabaseConnection.getConnection()) {

            if (conn == null) {
                return daftar;
            }

            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                while (rs.next()) {
                    daftar.add(new model.Customer(
                        rs.getInt("id_customer"),
                        rs.getString("nama_customer"),
                        rs.getString("no_wa")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan customer: " + e.getMessage());
        }

        return daftar;
    }

    // mengubah data customer
    public static boolean ubah(model.Customer customer) {
        String sql = "update customer set nama_customer = ?, no_wa = ? "
                   + "where id_customer = ?";

        try (Connection conn = DatabaseConnection.getConnection()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, customer.getNamaCustomer());
                ps.setString(2, customer.getNoWa());
                ps.setInt(3, customer.getIdCustomer());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal mengubah customer: " + e.getMessage());
            return false;
        }
    }

    // menghapus data customer
    public static boolean hapus(int idCustomer) {
        String sql = "delete from customer where id_customer = ?";

        try (Connection conn = DatabaseConnection.getConnection()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idCustomer);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("gagal menghapus customer: " + e.getMessage());
            return false;
        }
    }
}