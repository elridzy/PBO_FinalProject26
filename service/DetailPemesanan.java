package service;

// mengimpor library collection
import java.util.List;

// class untuk mengatur proses data detail pemesanan
public class DetailPemesanan {

    // memvalidasi dan menambahkan data detail pemesanan
    public static boolean tambah(model.DetailPemesanan detailPemesanan) {

        if (detailPemesanan == null) {
            return false;
        }

        if (detailPemesanan.getIdPemesanan() <= 0
                || detailPemesanan.getIdDetailJasa() <= 0
                || detailPemesanan.getHargaJasa() <= 0
                || detailPemesanan.getSubtotal() <= 0) {
            return false;
        }

        return crud.DetailPemesanan.tambah(detailPemesanan);
    }

    // menampilkan seluruh data detail pemesanan
    public static List<model.DetailPemesanan> tampil() {
        return crud.DetailPemesanan.tampil();
    }

    // memvalidasi dan mengubah data detail pemesanan
    public static boolean ubah(model.DetailPemesanan detailPemesanan) {

        if (detailPemesanan == null
                || detailPemesanan.getIdDetailPemesanan() <= 0) {
            return false;
        }

        if (detailPemesanan.getIdPemesanan() <= 0
                || detailPemesanan.getIdDetailJasa() <= 0
                || detailPemesanan.getHargaJasa() <= 0
                || detailPemesanan.getSubtotal() <= 0) {
            return false;
        }

        return crud.DetailPemesanan.ubah(detailPemesanan);
    }

    // memvalidasi dan menghapus detail pemesanan
    public static boolean hapus(int idDetailPemesanan) {

        if (idDetailPemesanan <= 0) {
            return false;
        }

        return crud.DetailPemesanan.hapus(idDetailPemesanan);
    }
}