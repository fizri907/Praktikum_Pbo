package com.motor.model;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Scanner untuk membaca input dari pengguna
        Scanner input = new Scanner(System.in);

        // ArrayList untuk menyimpan data motor, pelanggan, dan transaksi
        ArrayList<Motor> daftarMotor = new ArrayList<>();
        ArrayList<Pelanggan> daftarPelanggan = new ArrayList<>();
        ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();

        // Data motor awal menggunakan superclass Motor
        daftarMotor.add(new Motor("Honda Vario 160", 27350000L));
        daftarMotor.add(new Motor("Yamaha NMAX Turbo", 32700000L));
        daftarMotor.add(new Motor("Suzuki GSX-R150", 35000000L));
        daftarMotor.add(new Motor("Kawasaki Ninja 250", 67000000L));
        daftarMotor.add(new Motor("Vespa Sprint S", 57000000L));

        // Data motor menggunakan subclass MotorMatic dan MotorManual (Inheritance)
        daftarMotor.add(new MotorMatic("Honda Beat", 18500000L, true));
        daftarMotor.add(new MotorManual("Yamaha Vixion", 25000000L, 6));

        // Username dan password admin
        String adminID = "fizri";
        String adminPW = "12345";

        // Looping menu utama terus berjalan sampai user memilih Exit
        while (true) {
            System.out.println("\n=== SISTEM PENJUALAN MOTOR ===");
            System.out.println("1. Login Admin");
            System.out.println("2. Login Pelanggan");
            System.out.println("3. Daftar Pelanggan");
            System.out.println("4. Exit");
            System.out.print("Pilih menu: ");
            int pilihan = input.nextInt(); input.nextLine();

            // Menu 1: Login Admin
            if (pilihan == 1) {
                System.out.print("ID Admin: ");
                String id = input.nextLine();
                System.out.print("Password: ");
                String pw = input.nextLine();

                // Cek apakah ID dan password admin sesuai
                if (id.equals(adminID) && pw.equals(adminPW)) {
                    while (true) {
                        System.out.println("\n=== MENU ADMIN ===");
                        System.out.println("1. Tambah Motor");
                        System.out.println("2. Lihat Motor");
                        System.out.println("3. Hapus Motor");
                        System.out.println("4. Kembali");
                        int menuAdmin = input.nextInt(); input.nextLine();

                        // Admin menambah motor baru
                        if (menuAdmin == 1) {
                            System.out.print("Merk: ");
                            String m = input.nextLine();
                            System.out.print("Harga: ");
                            long h = input.nextLong(); input.nextLine();
                            daftarMotor.add(new Motor(m, h));
                            System.out.println("Motor berhasil ditambahkan.");

                            // Admin melihat daftar motor
                        } else if (menuAdmin == 2) {
                            System.out.println("\n+-----+----------------------+-----------------+");
                            System.out.println("| NO  |      MERK MOTOR      |      HARGA      |");
                            System.out.println("+-----+----------------------+-----------------+");
                            for (int i = 0; i < daftarMotor.size(); i++) {
                                System.out.printf("| %-3d | %-20s | Rp%-12d |\n", (i+1), daftarMotor.get(i).getMerk(), daftarMotor.get(i).getHarga());
                            }
                            System.out.println("+-----+----------------------+-----------------+");

                            // Admin menghapus motor berdasarkan nomor
                        } else if (menuAdmin == 3) {
                            System.out.print("No dihapus: ");
                            int no = input.nextInt(); input.nextLine();
                            if (no > 0 && no <= daftarMotor.size()) {
                                daftarMotor.remove(no - 1);
                                System.out.println("Motor berhasil dihapus.");
                            } else {
                                System.out.println("Nomor tidak valid.");
                            }

                            // Kembali ke menu utama
                        } else if (menuAdmin == 4) break;
                    }
                } else {
                    System.out.println("ID atau password salah.");
                }

                // Menu 2: Login Pelanggan
            } else if (pilihan == 2) {
                // Cek apakah sudah ada pelanggan yang terdaftar
                if (daftarPelanggan.isEmpty()) {
                    System.out.println("Belum ada pelanggan.");
                } else {
                    System.out.print("Username: ");
                    String u = input.nextLine();
                    System.out.print("Password: ");
                    String p = input.nextLine();

                    // Mencari pelanggan yang sesuai dengan username dan password
                    Pelanggan userAktif = null;
                    for (Pelanggan plg : daftarPelanggan) {
                        if (plg.getUsername().equals(u) && plg.getPassword().equals(p)) {
                            userAktif = plg;
                            break;
                        }
                    }

                    // Jika pelanggan ditemukan, tampilkan daftar motor
                    if (userAktif != null) {
                        System.out.println("\nSilakan Pilih Motor:");
                        for (int i = 0; i < daftarMotor.size(); i++) {
                            System.out.println((i+1) + ". " + daftarMotor.get(i).getMerk());
                        }
                        System.out.print("Pilih No: ");
                        int no = input.nextInt(); input.nextLine();

                        // Membuat transaksi berdasarkan motor yang dipilih
                        if (no > 0 && no <= daftarMotor.size()) {
                            Transaksi t = new Transaksi(daftarMotor.get(no-1), userAktif, 1);
                            t.tampilDetailTransaksi();
                        } else {
                            System.out.println("Nomor tidak valid.");
                        }
                    } else {
                        System.out.println("Username atau password salah.");
                    }
                }

                // Menu 3: Daftar Pelanggan baru
            } else if (pilihan == 3) {
                System.out.print("Username baru: ");
                String un = input.nextLine();
                System.out.print("Password baru: ");
                String pw = input.nextLine();
                daftarPelanggan.add(new Pelanggan(un, pw));
                System.out.println("Pendaftaran berhasil.");

                // Menu 4: Keluar dari program
            } else if (pilihan == 4) break;
        }
    }
}