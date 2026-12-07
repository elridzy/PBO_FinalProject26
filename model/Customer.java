package model;

// class untuk menyimpan data customer
public class Customer {

    private int idCustomer;
    private String namaCustomer;
    private String noWa;

    public Customer() {
    }

    public Customer(int idCustomer, String namaCustomer, String noWa) {
        this.idCustomer = idCustomer;
        this.namaCustomer = namaCustomer;
        this.noWa = noWa;
    }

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

    public String getNoWa() {
        return noWa;
    }

    public void setNoWa(String noWa) {
        this.noWa = noWa;
    }
}