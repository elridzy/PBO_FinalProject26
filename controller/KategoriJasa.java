package controller;

import java.util.List;

// class untuk mengatur controller kategori jasa
public class KategoriJasa {

    // menambahkan data kategori jasa
    public static boolean tambah(model.KategoriJasa kategori) {
        return service.KategoriJasa.tambah(kategori);
    }

    // menampilkan seluruh data kategori jasa
    public static List<model.KategoriJasa> tampil() {
        return service.KategoriJasa.tampil();
    }

    // mengubah data kategori jasa
    public static boolean ubah(model.KategoriJasa kategori) {
        return service.KategoriJasa.ubah(kategori);
    }

    // menghapus data kategori jasa
    public static boolean hapus(int idKategoriJasa) {
        return service.KategoriJasa.hapus(idKategoriJasa);
    }
}