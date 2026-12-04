package model;

// class untuk merepresentasikan data pembayaran
public class Pembayaran {

    // deklarasi atribut pembayaran
    private int idPembayaran;
    private int idPemesanan;
    private java.sql.Timestamp tanggalPembayaran;
    private int jumlahPembayaran;
    private String buktiPembayaran;
    private String statusPembayaran;

    // constructor kosong
    public Pembayaran() {
    }

    // constructor dengan parameter
    public Pembayaran(int idPembayaran, int idPemesanan,
                      java.sql.Timestamp tanggalPembayaran,
                      int jumlahPembayaran, String buktiPembayaran,
                      String statusPembayaran) {
        this.idPembayaran = idPembayaran;
        this.idPemesanan = idPemesanan;
        this.tanggalPembayaran = tanggalPembayaran;
        this.jumlahPembayaran = jumlahPembayaran;
        this.buktiPembayaran = buktiPembayaran;
        this.statusPembayaran = statusPembayaran;
    }

    // getter dan setter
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

    public java.sql.Timestamp getTanggalPembayaran() {
        return tanggalPembayaran;
    }

    public void setTanggalPembayaran(java.sql.Timestamp tanggalPembayaran) {
        this.tanggalPembayaran = tanggalPembayaran;
    }

    public int getJumlahPembayaran() {
        return jumlahPembayaran;
    }

    public void setJumlahPembayaran(int jumlahPembayaran) {
        this.jumlahPembayaran = jumlahPembayaran;
    }

    public String getBuktiPembayaran() {
        return buktiPembayaran;
    }

    public void setBuktiPembayaran(String buktiPembayaran) {
        this.buktiPembayaran = buktiPembayaran;
    }

    public String getStatusPembayaran() {
        return statusPembayaran;
    }

    public void setStatusPembayaran(String statusPembayaran) {
        this.statusPembayaran = statusPembayaran;
    }
}