package model;

// class untuk menyimpan data pembayaran
public class Pembayaran {

    private int idPembayaran;
    private int idPemesanan;
    private int jumlahPembayaran;
    private String statusPembayaran;

    public Pembayaran() {
    }

    public Pembayaran(int idPembayaran, int idPemesanan,
            int jumlahPembayaran, String statusPembayaran) {
        this.idPembayaran = idPembayaran;
        this.idPemesanan = idPemesanan;
        this.jumlahPembayaran = jumlahPembayaran;
        this.statusPembayaran = statusPembayaran;
    }

    public int getIdPembayaran() {
        return idPembayaran;
    }

    public void setIdPembayaran(int idPembayaran) {
        this.idPembayaran = idPembayaran;
    }

    public int getIdPemesanan() {
        return idPemesanan;
    }

    public void setIdPemesanan(int idPemesanan) {
        this.idPemesanan = idPemesanan;
    }

    public int getJumlahPembayaran() {
        return jumlahPembayaran;
    }

    public void setJumlahPembayaran(int jumlahPembayaran) {
        this.jumlahPembayaran = jumlahPembayaran;
    }

    public String getStatusPembayaran() {
        return statusPembayaran;
    }

    public void setStatusPembayaran(String statusPembayaran) {
        this.statusPembayaran = statusPembayaran;
    }
}