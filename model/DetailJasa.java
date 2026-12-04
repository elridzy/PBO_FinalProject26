package model;

// class untuk merepresentasikan data detail jasa
public class DetailJasa {

    // deklarasi atribut detail jasa
    private int idDetailJasa;
    private int idKategoriJasa;
    private int idEditor;
    private String gambarPortofolio;
    private String namaJasa;
    private String deskripsiJasa;
    private int hargaJasa;
    private java.sql.Date tanggalUpload;

    // constructor kosong
    public DetailJasa() {
    }

    // constructor dengan parameter
    public DetailJasa(int idDetailJasa, int idKategoriJasa, int idEditor,
                      String gambarPortofolio, String namaJasa,
                      String deskripsiJasa, int hargaJasa,
                      java.sql.Date tanggalUpload) {
        this.idDetailJasa = idDetailJasa;
        this.idKategoriJasa = idKategoriJasa;
        this.idEditor = idEditor;
        this.gambarPortofolio = gambarPortofolio;
        this.namaJasa = namaJasa;
        this.deskripsiJasa = deskripsiJasa;
        this.hargaJasa = hargaJasa;
        this.tanggalUpload = tanggalUpload;
    }

    // getter dan setter
    public int getIdDetailJasa() {
        return idDetailJasa;
    }

    public void setIdDetailJasa(int idDetailJasa) {
        this.idDetailJasa = idDetailJasa;
    }

    public int getIdKategoriJasa() {
        return idKategoriJasa;
    }

    public void setIdKategoriJasa(int idKategoriJasa) {
        this.idKategoriJasa = idKategoriJasa;
    }

    public int getIdEditor() {
        return idEditor;
    }

    public void setIdEditor(int idEditor) {
        this.idEditor = idEditor;
    }

    public String getGambarPortofolio() {
        return gambarPortofolio;
    }

    public void setGambarPortofolio(String gambarPortofolio) {
        this.gambarPortofolio = gambarPortofolio;
    }

    public String getNamaJasa() {
        return namaJasa;
    }

    public void setNamaJasa(String namaJasa) {
        this.namaJasa = namaJasa;
    }

    public String getDeskripsiJasa() {
        return deskripsiJasa;
    }

    public void setDeskripsiJasa(String deskripsiJasa) {
        this.deskripsiJasa = deskripsiJasa;
    }

    public int getHargaJasa() {
        return hargaJasa;
    }

    public void setHargaJasa(int hargaJasa) {
        this.hargaJasa = hargaJasa;
    }

    public java.sql.Date getTanggalUpload() {
        return tanggalUpload;
    }

    public void setTanggalUpload(java.sql.Date tanggalUpload) {
        this.tanggalUpload = tanggalUpload;
    }
}