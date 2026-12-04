package service;

// mengimpor library collection
import java.util.List;

// class untuk mengatur proses data pembayaran
public class Pembayaran {

    // memvalidasi dan menambahkan data pembayaran
    public static boolean tambah(model.Pembayaran pembayaran) {

        if (pembayaran == null) {
            return false;
        }

        if (pembayaran.getIdPemesanan() <= 0
                || pembayaran.getJumlahPembayaran() <= 0
                || pembayaran.getStatusPembayaran() == null
                || pembayaran.getStatusPembayaran().trim().isEmpty()) {
            return false;
        }

        return crud.Pembayaran.tambah(pembayaran);
    }

    // menampilkan seluruh data pembayaran
    public static List<model.Pembayaran> tampil() {
        return crud.Pembayaran.tampil();
    }

    // memvalidasi dan mengubah data pembayaran
    public static boolean ubah(model.Pembayaran pembayaran) {

        if (pembayaran == null || pembayaran.getIdPembayaran() <= 0) {
            return false;
        }

        if (pembayaran.getIdPemesanan() <= 0
                || pembayaran.getJumlahPembayaran() <= 0
                || pembayaran.getStatusPembayaran() == null
                || pembayaran.getStatusPembayaran().trim().isEmpty()) {
            return false;
        }

        return crud.Pembayaran.ubah(pembayaran);
    }

    // memvalidasi dan menghapus data pembayaran
    public static boolean hapus(int idPembayaran) {

        if (idPembayaran <= 0) {
            return false;
        }

        return crud.Pembayaran.hapus(idPembayaran);
    }
}