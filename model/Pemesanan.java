package model;

// class untuk merepresentasikan data pemesanan
public class Pemesanan {

    // deklarasi atribut pemesanan
    private int idPemesanan;
    private int idCustomer;
    private java.sql.Timestamp tanggalPemesanan;
    private int totalHarga;
    private String statusPemesanan;

    // constructor kosong
    public Pemesanan() {
    }

    // constructor dengan parameter
    public Pemesanan(int idPemesanan, int idCustomer,
                     java.sql.Timestamp tanggalPemesanan,
                     int totalHarga, String statusPemesanan) {
        this.idPemesanan = idPemesanan;
        this.idCustomer = idCustomer;
        this.tanggalPemesanan = tanggalPemesanan;
        this.totalHarga = totalHarga;
        this.statusPemesanan = statusPemesanan;
    }

    // getter dan setter
    public int getIdPemesanan() {
        return idPemesanan;
    }

    public void setIdPemesanan(int idPemesanan) {
        this.idPemesanan = idPemesanan;
    }

    public int getIdCustomer() {
        return idCustomer;
    }

    public void setIdCustomer(int idCustomer) {
        this.idCustomer = idCustomer;
    }

    public java.sql.Timestamp getTanggalPemesanan() {
        return tanggalPemesanan;
    }

    public void setTanggalPemesanan(java.sql.Timestamp tanggalPemesanan) {
        this.tanggalPemesanan = tanggalPemesanan;
    }

    public int getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(int totalHarga) {
        this.totalHarga = totalHarga;
    }

    public String getStatusPemesanan() {
        return statusPemesanan;
    }

    public void setStatusPemesanan(String statusPemesanan) {
        this.statusPemesanan = statusPemesanan;
    }
}