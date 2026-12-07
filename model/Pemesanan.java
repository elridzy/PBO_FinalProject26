package model;

// class untuk menyimpan data pemesanan
public class Pemesanan {

    private int idPemesanan;
    private int idCustomer;
    private int totalHarga;
    private String statusPemesanan;

    public Pemesanan() {
    }

    public Pemesanan(int idPemesanan, int idCustomer, int totalHarga,
            String statusPemesanan) {
        this.idPemesanan = idPemesanan;
        this.idCustomer = idCustomer;
        this.totalHarga = totalHarga;
        this.statusPemesanan = statusPemesanan;
    }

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