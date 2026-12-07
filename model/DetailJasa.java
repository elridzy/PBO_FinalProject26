package model;

// class untuk menyimpan data detail jasa
public class DetailJasa {

    private int idDetailJasa;
    private int idKategoriJasa;
    private int idEditor;
    private String namaJasa;
    private int hargaJasa;

    public DetailJasa() {
    }

    public DetailJasa(int idDetailJasa, int idKategoriJasa, int idEditor,
            String namaJasa, int hargaJasa) {
        this.idDetailJasa = idDetailJasa;
        this.idKategoriJasa = idKategoriJasa;
        this.idEditor = idEditor;
        this.namaJasa = namaJasa;
        this.hargaJasa = hargaJasa;
    }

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

    public String getNamaJasa() {
        return namaJasa;
    }

    public void setNamaJasa(String namaJasa) {
        this.namaJasa = namaJasa;
    }

    public int getHargaJasa() {
        return hargaJasa;
    }

    public void setHargaJasa(int hargaJasa) {
        this.hargaJasa = hargaJasa;
    }
}