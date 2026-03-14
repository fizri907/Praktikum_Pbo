package com.motor;

import com.motor.model.*;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Motor> daftarMotor = new ArrayList<>();
        ArrayList<Pelanggan> daftarPelanggan = new ArrayList<>();
        ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();

        // 5 Data Motor Awal
        daftarMotor.add(new Motor("Honda Vario 160", 27350000L));
        daftarMotor.add(new Motor("Yamaha NMAX Turbo", 32700000L));
        daftarMotor.add(new Motor("Suzuki GSX-R150", 35000000L));
        daftarMotor.add(new Motor("Kawasaki Ninja 250", 67000000L));
        daftarMotor.add(new Motor("Vespa Sprint S", 57000000L));

        String adminID = "fizri";
        String adminPW = "12345";

        while (true) {
            System.out.println("\n=== SISTEM PENJUALAN MOTOR ===");
            System.out.println("1. Login Admin\n2. Login Pelanggan\n3. Daftar Pelanggan\n4. Exit");
            System.out.print("Pilih menu: ");
            int pilihan = input.nextInt(); input.nextLine();

            if (pilihan == 1) {
                System.out.print("ID Admin: "); String id = input.nextLine();
                System.out.print("Password: "); String pw = input.nextLine();
                if (id.equals(adminID) && pw.equals(adminPW)) {
                    while (true) {
                        System.out.println("\n=== MENU ADMIN ===");
                        System.out.println("1. Tambah Motor\n2. Lihat Motor\n3. Hapus Motor\n4. Kembali");
                        int menuAdmin = input.nextInt(); input.nextLine();
                        if (menuAdmin == 1) {
                            System.out.print("Merk: "); String m = input.nextLine();
                            System.out.print("Harga: "); long h = input.nextLong();
                            daftarMotor.add(new Motor(m, h));
                        } else if (menuAdmin == 2) {
                            System.out.println("\n+-----+----------------------+-----------------+");
                            System.out.println("| NO  |      MERK MOTOR      |      HARGA      |");
                            System.out.println("+-----+----------------------+-----------------+");
                            for (int i = 0; i < daftarMotor.size(); i++) {
                                System.out.printf("| %-3d | %-20s | Rp%-12d |\n", (i+1), daftarMotor.get(i).getMerk(), daftarMotor.get(i).getHarga());
                            }
                            System.out.println("+-----+----------------------+-----------------+");
                        } else if (menuAdmin == 3) {
                            System.out.print("No dihapus: "); int no = input.nextInt();
                            if (no > 0 && no <= daftarMotor.size()) daftarMotor.remove(no-1);
                        } else if (menuAdmin == 4) break;
                    }
                }
            } else if (pilihan == 2) {
                if (daftarPelanggan.isEmpty()) {
                    System.out.println("Belum ada pelanggan.");
                } else {
                    System.out.print("Username: "); String u = input.nextLine();
                    System.out.print("Password: "); String p = input.nextLine();
                    Pelanggan userAktif = null;
                    for (Pelanggan plg : daftarPelanggan) {
                        if (plg.getUsername().equals(u) && plg.getPassword().equals(p)) { userAktif = plg; break; }
                    }
                    if (userAktif != null) {
                        System.out.println("\nSilakan Pilih Motor:");
                        for (int i=0; i<daftarMotor.size(); i++) System.out.println((i+1) + ". " + daftarMotor.get(i).getMerk());
                        System.out.print("Pilih No: "); int no = input.nextInt();
                        if (no > 0 && no <= daftarMotor.size()) {
                            Transaksi t = new Transaksi(daftarMotor.get(no-1), userAktif, 1);
                            t.tampilDetailTransaksi();
                        }
                    }
                }
            } else if (pilihan == 3) {
                System.out.print("Username baru: "); String un = input.nextLine();
                System.out.print("Password baru: "); String pw = input.nextLine();
                daftarPelanggan.add(new Pelanggan(un, pw));
            } else if (pilihan == 4) break;
        }
    }
}