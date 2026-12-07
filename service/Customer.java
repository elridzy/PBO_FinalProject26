package service;

import java.util.List;

// class untuk mengatur layanan customer
public class Customer {

    // menambahkan data customer
    public static boolean tambah(model.Customer customer) {
        return crud.Customer.tambah(customer);
    }

    // menampilkan seluruh data customer
    public static List<model.Customer> tampil() {
        return crud.Customer.tampil();
    }

    // mengubah data customer
    public static boolean ubah(model.Customer customer) {
        return crud.Customer.ubah(customer);
    }

    // menghapus data customer
    public static boolean hapus(int idCustomer) {
        return crud.Customer.hapus(idCustomer);
    }
}