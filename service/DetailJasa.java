package service;

import java.util.List;

// class untuk mengatur layanan detail jasa
public class DetailJasa {

    // menambahkan data detail jasa
    public static boolean tambah(model.DetailJasa detail) {
        return crud.DetailJasa.tambah(detail);
    }

    // menampilkan seluruh data detail jasa
    public static List<model.DetailJasa> tampil() {
        return crud.DetailJasa.tampil();
    }

    // mengubah data detail jasa
    public static boolean ubah(model.DetailJasa detail) {
        return crud.DetailJasa.ubah(detail);
    }

    // menghapus data detail jasa
    public static boolean hapus(int idDetailJasa) {
        return crud.DetailJasa.hapus(idDetailJasa);
    }
}