package service;

// mengimpor library collection
import java.util.List;

// class untuk mengatur proses data customer
public class Customer {

    // memvalidasi dan menambahkan data customer
    public static boolean tambah(model.Customer customer) {

        if (customer == null) {
            return false;
        }

        if (customer.getNamaCustomer() == null
                || customer.getNamaCustomer().trim().isEmpty()
                || customer.getEmail() == null
                || customer.getEmail().trim().isEmpty()
                || customer.getNoWa() == null
                || customer.getNoWa().trim().isEmpty()
                || customer.getPassword() == null
                || customer.getPassword().trim().isEmpty()) {
            return false;
        }

        return crud.Customer.tambah(customer);
    }

    // menampilkan seluruh data customer
    public static List<model.Customer> tampil() {
        return crud.Customer.tampil();
    }

    // memvalidasi dan mengubah data customer
    public static boolean ubah(model.Customer customer) {

        if (customer == null || customer.getIdCustomer() <= 0) {
            return false;
        }

        if (customer.getNamaCustomer() == null
                || customer.getNamaCustomer().trim().isEmpty()
                || customer.getEmail() == null
                || customer.getEmail().trim().isEmpty()
                || customer.getNoWa() == null
                || customer.getNoWa().trim().isEmpty()
                || customer.getPassword() == null
                || customer.getPassword().trim().isEmpty()) {
            return false;
        }

        return crud.Customer.ubah(customer);
    }

    // memvalidasi dan menghapus data customer
    public static boolean hapus(int idCustomer) {

        if (idCustomer <= 0) {
            return false;
        }

        return crud.Customer.hapus(idCustomer);
    }
}