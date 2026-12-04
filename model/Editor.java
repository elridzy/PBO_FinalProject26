package model;

// class untuk merepresentasikan data editor
public class Editor {

    // deklarasi atribut editor
    private int idEditor;
    private String username;
    private String noWa;
    private String usernameIg;

    // constructor kosong
    public Editor() {
    }

    // constructor dengan parameter
    public Editor(int idEditor, String username, String noWa, String usernameIg) {
        this.idEditor = idEditor;
        this.username = username;
        this.noWa = noWa;
        this.usernameIg = usernameIg;
    }

    // getter dan setter
    public int getIdEditor() {
        return idEditor;
    }

    public void setIdEditor(int idEditor) {
        this.idEditor = idEditor;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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