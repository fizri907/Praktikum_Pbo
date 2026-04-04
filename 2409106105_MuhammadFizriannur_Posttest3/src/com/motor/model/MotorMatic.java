package com.motor.model;

public class MotorMatic extends Motor {
    private boolean adaStartOtomatis;

    public MotorMatic(String merk, long harga, boolean adaStartOtomatis) {
        super(merk, harga);
        this.adaStartOtomatis = adaStartOtomatis;
    }

    public boolean isAdaStartOtomatis() {
        return adaStartOtomatis;
    }

    public void tampilMotor() {
        super.tampilMotor();
        System.out.println("Tipe  : Motor Matic");
        System.out.println("Start Otomatis: " + (adaStartOtomatis ? "Ada" : "Tidak Ada"));
    }
}