package com.motor.model;

public class Motor {
    private String merk;
    private long harga; // Diubah ke long

    public Motor(String merk, long harga) {
        this.merk = merk;
        this.harga = harga;
    }

    public String getMerk() {
        return merk;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public long getHarga() {
        return harga;
    }

    public void setHarga(long harga) {
        if (harga < 0) {
            System.out.println("Harga tidak boleh negatif.");
            this.harga = 0;
        } else {
            this.harga = harga;
        }
    }

    public void tampilMotor() {
        System.out.println("Merk  : " + this.merk);
        System.out.println("Harga : " + this.harga);
    }
}