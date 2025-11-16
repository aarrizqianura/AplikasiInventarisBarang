package model;

public class Item {
    private String nama;
    private int jumlah;
    private double harga;
    private String kategori;

    public Item(String nama, int jumlah, double harga, String kategori) {
        this.nama = nama;
        this.jumlah = jumlah;
        this.harga = harga;
        this.kategori = kategori;
    }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public int getJumlah() { return jumlah; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }
}
