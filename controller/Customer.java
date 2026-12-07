package controller;

import java.util.List;

// class untuk mengatur controller customer
public class Customer {

    // menambahkan data customer
    public static boolean tambah(model.Customer customer) {
        return service.Customer.tambah(customer);
    }

    // menampilkan seluruh data customer
    public static List<model.Customer> tampil() {
        return service.Customer.tampil();
    }

    // mengubah data customer
    public static boolean ubah(model.Customer customer) {
        return service.Customer.ubah(customer);
    }

    // menghapus data customer
    public static boolean hapus(int idCustomer) {
        return service.Customer.hapus(idCustomer);
    }
}