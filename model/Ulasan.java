package model;

// class untuk menyimpan data ulasan
public class Ulasan {

    private int idUlasan;
    private int idDetailPemesanan;
    private int rating;
    private String komentar;

    public Ulasan() {
    }

    public Ulasan(int idUlasan, int idDetailPemesanan,
            int rating, String komentar) {
        this.idUlasan = idUlasan;
        this.idDetailPemesanan = idDetailPemesanan;
        this.rating = rating;
        this.komentar = komentar;
    }

    public int getIdUlasan() {
        return idUlasan;
    }

    public void setIdUlasan(int idUlasan) {
        this.idUlasan = idUlasan;
    }

    public int getIdDetailPemesanan() {
        return idDetailPemesanan;
    }

    public void setIdDetailPemesanan(int idDetailPemesanan) {
        this.idDetailPemesanan = idDetailPemesanan;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getKomentar() {
        return komentar;
    }

    public void setKomentar(String komentar) {
        this.komentar = komentar;
    }
}