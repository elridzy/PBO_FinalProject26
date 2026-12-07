package model;

// class untuk menyimpan data detail pemesanan
public class DetailPemesanan {

    private int idDetailPemesanan;
    private int idPemesanan;
    private int idDetailJasa;
    private int jumlahJasa;
    private int hargaJasa;
    private int subtotal;

    public DetailPemesanan() {
    }

    public DetailPemesanan(int idDetailPemesanan, int idPemesanan,
            int idDetailJasa, int jumlahJasa, int hargaJasa, int subtotal) {
        this.idDetailPemesanan = idDetailPemesanan;
        this.idPemesanan = idPemesanan;
        this.idDetailJasa = idDetailJasa;
        this.jumlahJasa = jumlahJasa;
        this.hargaJasa = hargaJasa;
        this.subtotal = subtotal;
    }

    public int getIdDetailPemesanan() {
        return idDetailPemesanan;
    }

    public void setIdDetailPemesanan(int idDetailPemesanan) {
        this.idDetailPemesanan = idDetailPemesanan;
    }

    public int getIdPemesanan() {
        return idPemesanan;
    }

    public void setIdPemesanan(int idPemesanan) {
        this.idPemesanan = idPemesanan;
    }

    public int getIdDetailJasa() {
        return idDetailJasa;
    }

    public void setIdDetailJasa(int idDetailJasa) {
        this.idDetailJasa = idDetailJasa;
    }

    public int getJumlahJasa() {
        return jumlahJasa;
    }

    public void setJumlahJasa(int jumlahJasa) {
        this.jumlahJasa = jumlahJasa;
    }

    public int getHargaJasa() {
        return hargaJasa;
    }

    public void setHargaJasa(int hargaJasa) {
        this.hargaJasa = hargaJasa;
    }

    public int getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(int subtotal) {
        this.subtotal = subtotal;
    }
}