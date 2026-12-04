package model;

// class untuk merepresentasikan data customer
public class Customer {

    // deklarasi atribut customer
    private int idCustomer;
    private String namaCustomer;
    private String email;
    private String noWa;
    private String password;
    private java.sql.Timestamp tanggalDaftar;

    // constructor kosong
    public Customer() {
    }

    // constructor dengan parameter
    public Customer(int idCustomer, String namaCustomer, String email,
                    String noWa, String password,
                    java.sql.Timestamp tanggalDaftar) {
        this.idCustomer = idCustomer;
        this.namaCustomer = namaCustomer;
        this.email = email;
        this.noWa = noWa;
        this.password = password;
        this.tanggalDaftar = tanggalDaftar;
    }

    // getter dan setter
    public int getIdCustomer() {
        return idCustomer;
    }

    public void setIdCustomer(int idCustomer) {
        this.idCustomer = idCustomer;
    }

    public String getNamaCustomer() {
        return namaCustomer;
    }

    public void setNamaCustomer(String namaCustomer) {
        this.namaCustomer = namaCustomer;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNoWa() {
        return noWa;
    }

    public void setNoWa(String noWa) {
        this.noWa = noWa;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public java.sql.Timestamp getTanggalDaftar() {
        return tanggalDaftar;
    }

    public void setTanggalDaftar(java.sql.Timestamp tanggalDaftar) {
        this.tanggalDaftar = tanggalDaftar;
    }
}