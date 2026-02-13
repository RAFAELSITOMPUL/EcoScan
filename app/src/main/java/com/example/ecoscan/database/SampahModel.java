package com.example.ecoscan.database;

public class SampahModel {
    private int id;
    private String kategori;
    private double berat;
    private String jenis;
    private String tanggal;
    private String imagePath;

    public SampahModel(int id, String kategori, double berat, String jenis, String tanggal, String imagePath) {
        this.id = id;
        this.kategori = kategori;
        this.berat = berat;
        this.jenis = jenis;
        this.tanggal = tanggal;
        this.imagePath = imagePath;
    }

    public SampahModel(String kategori, double berat, String jenis, String tanggal, String imagePath) {
        this.kategori = kategori;
        this.berat = berat;
        this.jenis = jenis;
        this.tanggal = tanggal;
        this.imagePath = imagePath;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public double getBerat() { return berat; }
    public void setBerat(double berat) { this.berat = berat; }

    public String getJenis() { return jenis; }
    public void setJenis(String jenis) { this.jenis = jenis; }

    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
}
