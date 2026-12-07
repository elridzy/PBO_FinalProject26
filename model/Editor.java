package model;

// class untuk menyimpan data editor
public class Editor {

    private int idEditor;
    private String namaEditor;
    private String noWa;
    private String usernameIg;

    public Editor() {
    }

    public Editor(int idEditor, String namaEditor, String noWa, String usernameIg) {
        this.idEditor = idEditor;
        this.namaEditor = namaEditor;
        this.noWa = noWa;
        this.usernameIg = usernameIg;
    }

    public int getIdEditor() {
        return idEditor;
    }

    public void setIdEditor(int idEditor) {
        this.idEditor = idEditor;
    }

    public String getNamaEditor() {
        return namaEditor;
    }

    public void setNamaEditor(String namaEditor) {
        this.namaEditor = namaEditor;
    }

    public String getNoWa() {
        return noWa;
    }

    public void setNoWa(String noWa) {
        this.noWa = noWa;
    }

    public String getUsernameIg() {
        return usernameIg;
    }

    public void setUsernameIg(String usernameIg) {
        this.usernameIg = usernameIg;
    }
}