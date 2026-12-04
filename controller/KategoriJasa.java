package controller;

// mengimpor library collection
import java.util.List;

// class untuk mengatur penghubung frame dan service kategori jasa
public class KategoriJasa {

    // menambahkan kategori jasa
    public static boolean tambah(model.KategoriJasa kategoriJasa) {
        return service.KategoriJasa.tambah(kategoriJasa);
    }

    // menampilkan seluruh data kategori jasa
    public static List<model.KategoriJasa> tampil() {
        return service.KategoriJasa.tampil();
    }

    // mengubah kategori jasa
    public static boolean ubah(model.KategoriJasa kategoriJasa) {
        return service.KategoriJasa.ubah(kategoriJasa);
    }

    // menghapus kategori jasa berdasarkan id
    public static boolean hapus(int idKategoriJasa) {
        return service.KategoriJasa.hapus(idKategoriJasa);
    }
}