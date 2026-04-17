package com.motor.model;

public class MotorManual extends Motor {
    private int jumlahGigi;

    public MotorManual(String merk, long harga, int jumlahGigi) {
        super(merk, harga);
        this.jumlahGigi = jumlahGigi;
    }

    @Override // Implementasi Abstract Method dari class Motor
    public void cekSpesifikasi() {
        System.out.println("Info: Motor manual menggunakan kopling dan rantai.");
    }

    @Override
    public void tampilMotor() {
        super.tampilMotor();
        System.out.printf("| %-15s : %-15s |\n", "TRANSMISI", "MANUAL");
        System.out.printf("| %-15s : %-1s GIGI        |\n", "GIGI", jumlahGigi);
        System.out.println("====================================");
    }
}