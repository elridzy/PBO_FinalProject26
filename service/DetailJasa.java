package service;

// mengimpor library collection
import java.util.List;

// class untuk mengatur proses data detail jasa
public class DetailJasa {

    // memvalidasi dan menambahkan data detail jasa
    public static boolean tambah(model.DetailJasa detailJasa) {

        if (detailJasa == null) {
            return false;
        }

        if (detailJasa.getIdKategoriJasa() <= 0
                || detailJasa.getIdEditor() <= 0
                || detailJasa.getGambarPortofolio() == null
                || detailJasa.getGambarPortofolio().trim().isEmpty()
                || detailJasa.getNamaJasa() == null
                || detailJasa.getNamaJasa().trim().isEmpty()
                || detailJasa.getHargaJasa() <= 0) {
            return false;
        }

        return crud.DetailJasa.tambah(detailJasa);
    }

    // menampilkan seluruh data detail jasa
    public static List<model.DetailJasa> tampil() {
        return crud.DetailJasa.tampil();
    }

    // memvalidasi dan mengubah data detail jasa
    public static boolean ubah(model.DetailJasa detailJasa) {

        if (detailJasa == null || detailJasa.getIdDetailJasa() <= 0) {
            return false;
        }

        if (detailJasa.getIdKategoriJasa() <= 0
                || detailJasa.getIdEditor() <= 0
                || detailJasa.getGambarPortofolio() == null
                || detailJasa.getGambarPortofolio().trim().isEmpty()
                || detailJasa.getNamaJasa() == null
                || detailJasa.getNamaJasa().trim().isEmpty()
                || detailJasa.getHargaJasa() <= 0) {
            return false;
        }

        return crud.DetailJasa.ubah(detailJasa);
    }

    // memvalidasi dan menghapus detail jasa
    public static boolean hapus(int idDetailJasa) {

        if (idDetailJasa <= 0) {
            return false;
        }

        return crud.DetailJasa.hapus(idDetailJasa);
    }
}