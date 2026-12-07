package model;

// class untuk menyimpan data kategori jasa
public class KategoriJasa {

    private int idKategoriJasa;
    private String namaKategori;

    public KategoriJasa() {
    }

    public KategoriJasa(int idKategoriJasa, String namaKategori) {
        this.idKategoriJasa = idKategoriJasa;
        this.namaKategori = namaKategori;
    }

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