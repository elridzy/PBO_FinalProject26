package model;

// class untuk merepresentasikan data detail pemesanan
public class DetailPemesanan {

    // deklarasi atribut detail pemesanan
    private int idDetailPemesanan;
    private int idPemesanan;
    private int idDetailJasa;
    private int hargaJasa;
    private int subtotal;

    // constructor kosong
    public DetailPemesanan() {
    }

    // constructor dengan parameter
    public DetailPemesanan(int idDetailPemesanan, int idPemesanan,
                           int idDetailJasa, int hargaJasa, int subtotal) {
        this.idDetailPemesanan = idDetailPemesanan;
        this.idPemesanan = idPemesanan;
        this.idDetailJasa = idDetailJasa;
        this.hargaJasa = hargaJasa;
        this.subtotal = subtotal;
    }

    // getter dan setter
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