package crud;

// mengimpor class database dan model customer
import db_koneksi.DatabaseConnection;
import model.Customer;

// mengimpor library sql dan collection
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// class untuk mengatur operasi crud customer
public class CustomerCRUD {

    // menambahkan data customer
    public static boolean tambah(Customer customer) {
        String sql = "insert into customer "
                + "(nama_customer, email, no_wa, password) "
                + "values (?, ?, ?, ?)";

        try (Connection koneksi = DatabaseConnection.getConnection();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, customer.getNamaCustomer());
            ps.setString(2, customer.getEmail());
            ps.setString(3, customer.getNoWa());
            ps.setString(4, customer.getPassword());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal menambahkan customer: " + e.getMessage());
            return false;
        }
    }

    // menampilkan seluruh data customer
    public static List<Customer> tampil() {
        List<Customer> daftarCustomer = new ArrayList<>();

        String sql = "select * from customer";

        try (Connection koneksi = DatabaseConnection.getConnection();
             PreparedStatement ps = koneksi.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Customer customer = new Customer();

                customer.setIdCustomer(rs.getInt("id_customer"));
                customer.setNamaCustomer(rs.getString("nama_customer"));
                customer.setEmail(rs.getString("email"));
                customer.setNoWa(rs.getString("no_wa"));
                customer.setPassword(rs.getString("password"));
                customer.setTanggalDaftar(rs.getTimestamp("tanggal_daftar"));

                daftarCustomer.add(customer);
            }

        } catch (SQLException e) {
            System.out.println("gagal menampilkan customer: " + e.getMessage());
        }

        return daftarCustomer;
    }

    // mengubah data customer
    public static boolean ubah(Customer customer) {
        String sql = "update customer set "
                + "nama_customer = ?, email = ?, no_wa = ?, password = ? "
                + "where id_customer = ?";

        try (Connection koneksi = DatabaseConnection.getConnection();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, customer.getNamaCustomer());
            ps.setString(2, customer.getEmail());
            ps.setString(3, customer.getNoWa());
            ps.setString(4, customer.getPassword());
            ps.setInt(5, customer.getIdCustomer());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal mengubah customer: " + e.getMessage());
            return false;
        }
    }

    // menghapus data customer berdasarkan id
    public static boolean hapus(int idCustomer) {
        String sql = "delete from customer where id_customer = ?";

        try (Connection koneksi = DatabaseConnection.getConnection();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setInt(1, idCustomer);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("gagal menghapus customer: " + e.getMessage());
            return false;
        }
    }
}