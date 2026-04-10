package com.motor.model;

public class MotorMatic extends Motor {
    private boolean adaStartOtomatis;

    public MotorMatic(String merk, long harga, boolean adaStartOtomatis) {
        super(merk, harga);
        this.adaStartOtomatis = adaStartOtomatis;
    }

    @Override // Polimorfisme Dinamis
    public void tampilMotor() {
        super.tampilMotor();
        System.out.printf("| %-15s : %-15s |\n", "TRANSMISI", "MATIC");
        System.out.printf("| %-15s : %-15s |\n", "START OTOMATIS", (adaStartOtomatis ? "ADA" : "TIDAK ADA"));
        System.out.println("====================================");
    }
}