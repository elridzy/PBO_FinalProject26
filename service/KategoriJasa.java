package service;

// mengimpor library collection
import java.util.List;

// class untuk mengatur proses data kategori jasa
public class KategoriJasa {

    // memvalidasi dan menambahkan kategori jasa
    public static boolean tambah(model.KategoriJasa kategoriJasa) {

        if (kategoriJasa == null) {
            return false;
        }

        if (kategoriJasa.getNamaKategori() == null
                || kategoriJasa.getNamaKategori().trim().isEmpty()) {
            return false;
        }

        return crud.KategoriJasa.tambah(kategoriJasa);
    }

    // menampilkan seluruh data kategori jasa
    public static List<model.KategoriJasa> tampil() {
        return crud.KategoriJasa.tampil();
    }

    // memvalidasi dan mengubah kategori jasa
    public static boolean ubah(model.KategoriJasa kategoriJasa) {

        if (kategoriJasa == null
                || kategoriJasa.getIdKategoriJasa() <= 0) {
            return false;
        }

        if (kategoriJasa.getNamaKategori() == null
                || kategoriJasa.getNamaKategori().trim().isEmpty()) {
            return false;
        }

        return crud.KategoriJasa.ubah(kategoriJasa);
    }

    // memvalidasi dan menghapus kategori jasa
    public static boolean hapus(int idKategoriJasa) {

        if (idKategoriJasa <= 0) {
            return false;
        }

        return crud.KategoriJasa.hapus(idKategoriJasa);
    }
}