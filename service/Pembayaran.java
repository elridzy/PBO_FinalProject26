package service;

import java.util.List;

// class untuk mengatur layanan pembayaran
public class Pembayaran {

    // menambahkan data pembayaran
    public static boolean tambah(model.Pembayaran pembayaran) {
        return crud.Pembayaran.tambah(pembayaran);
    }

    // menampilkan seluruh data pembayaran
    public static List<model.Pembayaran> tampil() {
        return crud.Pembayaran.tampil();
    }

    // mengubah data pembayaran
    public static boolean ubah(model.Pembayaran pembayaran) {
        return crud.Pembayaran.ubah(pembayaran);
    }

    // menghapus data pembayaran
    public static boolean hapus(int idPembayaran) {
        return crud.Pembayaran.hapus(idPembayaran);
    }
}