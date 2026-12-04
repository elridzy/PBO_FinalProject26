package model;

// class untuk merepresentasikan data kategori jasa
public class KategoriJasa {

    // deklarasi atribut kategori jasa
    private int idKategoriJasa;
    private String namaKategori;

    // constructor kosong
    public KategoriJasa() {
    }

    // constructor dengan parameter
    public KategoriJasa(int idKategoriJasa, String namaKategori) {
        this.idKategoriJasa = idKategoriJasa;
        this.namaKategori = namaKategori;
    }

    // getter dan setter
    public int getIdKategoriJasa() {
        return idKategoriJasa;
    }

    public void setIdKategoriJasa(int idKategoriJasa) {
        this.idKategoriJasa = idKategoriJasa;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    public void setNamaKategori(String namaKategori) {
        this.namaKategori = namaKategori;
    }
}