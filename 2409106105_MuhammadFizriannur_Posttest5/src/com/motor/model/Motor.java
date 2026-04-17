package com.motor.model;

// Ditambahkan kata kunci abstract
public abstract class Motor {
    private String merk;
    private long harga;

    public Motor(String merk, long harga) {
        this.merk = merk;
        this.harga = harga;
    }

    // Abstract method: tidak punya body {} [cite: 16]
    public abstract void cekSpesifikasi();

    // Overloading Statis 1 (Kode lama dipertahankan)
    public void setHarga(long harga) {
        if (harga < 0) {
            System.out.println("(!) Harga tidak boleh negatif.");
            this.harga = 0;
        } else {
            this.harga = harga;
            System.out.println("✔ Harga berhasil diperbarui.");
        }
    }

    // Overloading Statis 2 (Kode lama dipertahankan)
    public void setHarga(int diskon) {
        if (diskon > 0 && diskon <= 100) {
            long potongan = (this.harga * diskon) / 100;
            this.harga -= potongan;
            System.out.println("✔ Diskon " + diskon + "% berhasil diterapkan.");
        }
    }

    public String getMerk() { return merk; }
    public long getHarga() { return harga; }

    public void tampilMotor() {
        System.out.println("====================================");
        System.out.printf("| %-15s : %-15s |\n", "MERK MOTOR", this.merk);
        System.out.printf("| %-15s : Rp%-13d |\n", "HARGA", this.harga);
    }
}