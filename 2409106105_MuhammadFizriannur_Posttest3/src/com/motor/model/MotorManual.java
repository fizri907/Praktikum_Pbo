package com.motor.model;

public class MotorManual extends Motor {
    private int jumlahGigi;

    public MotorManual(String merk, long harga, int jumlahGigi) {
        super(merk, harga);
        this.jumlahGigi = jumlahGigi;
    }

    public int getJumlahGigi() {
        return jumlahGigi;
    }

    public void tampilMotor() {
        super.tampilMotor();
        System.out.println("Tipe  : Motor Manual");
        System.out.println("Jumlah Gigi: " + jumlahGigi);
    }
}