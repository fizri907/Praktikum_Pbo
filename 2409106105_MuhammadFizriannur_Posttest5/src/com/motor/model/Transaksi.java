package com.motor.model;

public class Transaksi {
    private Motor motor;
    private Pelanggan pelanggan;
    private int jumlah;

    public Transaksi(Motor motor, Pelanggan pelanggan, int jumlah) {
        this.motor = motor;
        this.pelanggan = pelanggan;
        this.jumlah = jumlah;
    }

    public void tampilDetailTransaksi() {
        System.out.println("Pelanggan : " + pelanggan.getUsername());
        System.out.println("Motor     : " + motor.getMerk());
        System.out.println("Jumlah    : " + jumlah);
        System.out.println("Total     : " + (motor.getHarga() * jumlah));
    }
}