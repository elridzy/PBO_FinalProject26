package service;

import java.util.List;

// class untuk mengatur layanan kategori jasa
public class KategoriJasa {

    // menambahkan data kategori jasa
    public static boolean tambah(model.KategoriJasa kategori) {
        return crud.KategoriJasa.tambah(kategori);
    }

    // menampilkan seluruh data kategori jasa
    public static List<model.KategoriJasa> tampil() {
        return crud.KategoriJasa.tampil();
    }

    // mengubah data kategori jasa
    public static boolean ubah(model.KategoriJasa kategori) {
        return crud.KategoriJasa.ubah(kategori);
    }

    // menghapus data kategori jasa
    public static boolean hapus(int idKategoriJasa) {
        return crud.KategoriJasa.hapus(idKategoriJasa);
    }
}