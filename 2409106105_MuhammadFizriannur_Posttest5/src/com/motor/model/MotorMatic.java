package com.motor.model;

// Menambahkan implements LayananPelanggan
public class MotorMatic extends Motor implements LayananPelanggan {
    private boolean adaStartOtomatis;

    public MotorMatic(String merk, long harga, boolean adaStartOtomatis) {
        super(merk, harga);
        this.adaStartOtomatis = adaStartOtomatis;
    }

    @Override // Implementasi Abstract Method dari class Motor
    public void cekSpesifikasi() {
        System.out.println("Info: Motor matic menggunakan transmisi V-Belt otomatis.");
    }

    @Override // Implementasi Interface LayananPelanggan
    public void hubungiCS() {
        System.out.println("Menghubungi CS khusus Matic di: 0812-XXXX");
    }

    @Override // Implementasi Interface LayananPelanggan
    public void klaimGaransi() {
        System.out.println("Garansi kelistrikan Matic aktif 1 tahun.");
    }

    @Override
    public void tampilMotor() {
        super.tampilMotor();
        System.out.printf("| %-15s : %-15s |\n", "TRANSMISI", "MATIC");
        System.out.printf("| %-15s : %-15s |\n", "START OTOMATIS", (adaStartOtomatis ? "ADA" : "TIDAK ADA"));
        System.out.println("====================================");
    }
}