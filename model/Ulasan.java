package model;

// class untuk merepresentasikan data ulasan
public class Ulasan {

    // deklarasi atribut ulasan
    private int idUlasan;
    private int idPemesanan;
    private int rating;
    private String komentar;
    private java.sql.Timestamp tanggalUlasan;

    // constructor kosong
    public Ulasan() {
    }

    // constructor dengan parameter
    public Ulasan(int idUlasan, int idPemesanan, int rating,
                  String komentar, java.sql.Timestamp tanggalUlasan) {
        this.idUlasan = idUlasan;
        this.idPemesanan = idPemesanan;
        this.rating = rating;
        this.komentar = komentar;
        this.tanggalUlasan = tanggalUlasan;
    }

    // getter dan setter
    public int getIdUlasan() {
        return idUlasan;
    }

    public void setIdUlasan(int idUlasan) {
        this.idUlasan = idUlasan;
    }

    public int getIdPemesanan() {
        return idPemesanan;
    }

    public void setIdPemesanan(int idPemesanan) {
        this.idPemesanan = idPemesanan;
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

    public java.sql.Timestamp getTanggalUlasan() {
        return tanggalUlasan;
    }

    public void setTanggalUlasan(java.sql.Timestamp tanggalUlasan) {
        this.tanggalUlasan = tanggalUlasan;
    }
}