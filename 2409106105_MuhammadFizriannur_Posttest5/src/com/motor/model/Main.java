package com.motor.model;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Motor> daftarMotor = new ArrayList<>();
        ArrayList<Pelanggan> daftarPelanggan = new ArrayList<>();

        // Data awal (Polymorphism) [cite: 14, 36]
        daftarMotor.add(new MotorMatic("Honda Vario 160", 27350000L, true));
        daftarMotor.add(new MotorMatic("Honda Beat", 18500000L, true));
        daftarMotor.add(new MotorManual("Yamaha Vixion", 25000000L, 6));

        String adminID = "fizri";
        String adminPW = "12345";

        while (true) {
            System.out.println("\n=======================================");
            System.out.println("|        SISTEM PENJUALAN MOTOR       |");
            System.out.println("=======================================");
            System.out.println("| 1. Login Admin                      |");
            System.out.println("| 2. Login Pelanggan                  |");
            System.out.println("| 3. Daftar Akun Baru                 |");
            System.out.println("| 4. Exit                             |");
            System.out.println("=======================================");
            System.out.print("Pilih menu: ");

            if (!input.hasNextInt()) {
                input.next();
                continue;
            }
            int pilihan = input.nextInt(); input.nextLine();

            if (pilihan == 1) {
                System.out.print("ID Admin: "); String id = input.nextLine();
                System.out.print("Password: "); String pw = input.nextLine();

                if (id.equals(adminID) && pw.equals(adminPW)) {
                    while (true) {
                        System.out.println("\n=======================================");
                        System.out.println("|      [ MENU KONTROL ADMIN ]         |");
                        System.out.println("=======================================");
                        System.out.println("| 1. Tambah Motor                     |");
                        System.out.println("| 2. Lihat Detail Motor (Override)    |");
                        System.out.println("| 3. Update Harga/Diskon (Overload)   |");
                        System.out.println("| 4. Hapus Motor                      |");
                        System.out.println("| 5. Kembali ke Menu Utama            |");
                        System.out.println("=======================================");
                        System.out.print("Pilih: ");
                        int menuAdmin = input.nextInt(); input.nextLine();

                        if (menuAdmin == 1) {
                            System.out.println("\n--- TAMBAH UNIT BARU ---");
                            System.out.println("Pilih Jenis: [1] Matic | [2] Manual");
                            System.out.print("Pilih: "); int jenis = input.nextInt(); input.nextLine();

                            System.out.print("Merk  : "); String m = input.nextLine();
                            System.out.print("Harga : "); long h = input.nextLong();

                            if (jenis == 1) {
                                System.out.print("Ada Start Otomatis? (true/false): ");
                                boolean aso = input.nextBoolean();
                                daftarMotor.add(new MotorMatic(m, h, aso));
                            } else {
                                System.out.print("Jumlah Gigi: ");
                                int gigi = input.nextInt();
                                daftarMotor.add(new MotorManual(m, h, gigi));
                            }
                            input.nextLine(); // Clear buffer
                            System.out.println("✔ Sukses: Motor berhasil ditambahkan.");

                        } else if (menuAdmin == 2) {
                            System.out.println("\n>>> DAFTAR DETAIL UNIT (OVERRIDING) <<<");
                            for (Motor m : daftarMotor) {
                                m.tampilMotor();
                                m.cekSpesifikasi(); // Abstraction: fokus pada apa yang dilakukan [cite: 8, 9]
                            }
                            System.out.print("\nTekan Enter untuk kembali...");
                            input.nextLine(); // Ini akan benar-benar menahan layar sekarang

                        } else if (menuAdmin == 3) {
                            System.out.println("\n>>> UPDATE HARGA (OVERLOADING) <<<");
                            for (int i = 0; i < daftarMotor.size(); i++) {
                                System.out.printf("| %-3d | %-20s |\n", (i+1), daftarMotor.get(i).getMerk());
                            }
                            System.out.print("Pilih No: "); int no = input.nextInt();
                            if (no > 0 && no <= daftarMotor.size()) {
                                System.out.println("\nMetode: [1] Set Harga Baru | [2] Diskon (%)");
                                System.out.print("Pilih: "); int met = input.nextInt();
                                if (met == 1) {
                                    System.out.print("Harga Baru: "); long hb = input.nextLong();
                                    daftarMotor.get(no-1).setHarga(hb);
                                } else {
                                    System.out.print("Diskon (%): "); int ds = input.nextInt();
                                    daftarMotor.get(no-1).setHarga(ds);
                                }
                            }
                            input.nextLine(); // Clear buffer

                        } else if (menuAdmin == 4) {
                            System.out.print("Masukkan Nomor Motor: "); int no = input.nextInt();
                            if (no > 0 && no <= daftarMotor.size()) {
                                System.out.println("✘ " + daftarMotor.get(no-1).getMerk() + " telah dihapus.");
                                daftarMotor.remove(no - 1);
                            }
                            input.nextLine(); // Clear buffer

                        } else if (menuAdmin == 5) break;
                    }
                } else {
                    System.out.println("(!) ID/Password Admin Salah.");
                }

            } else if (pilihan == 2) {
                if (daftarPelanggan.isEmpty()) {
                    System.out.println("(!) Belum ada pelanggan. Silakan daftar akun dulu.");
                } else {
                    System.out.print("Username: "); String u = input.nextLine();
                    System.out.print("Password: "); String p = input.nextLine();

                    Pelanggan userAktif = null;
                    for (Pelanggan plg : daftarPelanggan) {
                        if (plg.getUsername().equals(u) && plg.getPassword().equals(p)) {
                            userAktif = plg;
                            break;
                        }
                    }

                    if (userAktif != null) {
                        System.out.println("\n✔ Login Berhasil! Selamat Datang, " + userAktif.getUsername());
                        while (true) {
                            System.out.println("\n=======================================");
                            System.out.println("|           UNIT TERSEDIA               |");
                            System.out.println("=======================================");
                            for (int i = 0; i < daftarMotor.size(); i++) {
                                System.out.printf("| %-3d | %-20s |\n", (i+1), daftarMotor.get(i).getMerk());
                            }
                            System.out.println("| " + (daftarMotor.size() + 1) + " | Kembali ke Menu Utama    |");
                            System.out.print("Pilih unit untuk detail & beli: ");
                            int beli = input.nextInt(); input.nextLine();

                            if (beli > 0 && beli <= daftarMotor.size()) {
                                Motor mPilihan = daftarMotor.get(beli - 1);
                                mPilihan.tampilMotor();
                                mPilihan.cekSpesifikasi();

                                if (mPilihan instanceof MotorMatic) {
                                    ((MotorMatic) mPilihan).hubungiCS(); // Panggilan Interface
                                }

                                System.out.print("\nKonfirmasi Beli? (y/n): ");
                                String konf = input.nextLine();
                                if (konf.equalsIgnoreCase("y")) {
                                    Transaksi t = new Transaksi(mPilihan, userAktif, 1);
                                    System.out.println("\n=======================================");
                                    System.out.println("|          STRUK PEMBELIAN            |");
                                    System.out.println("=======================================");
                                    t.tampilDetailTransaksi();
                                    System.out.println("=======================================");
                                    System.out.println("✔ Transaksi Berhasil!");
                                    System.out.print("\nTekan Enter untuk lanjut...");
                                    input.nextLine();
                                    break;
                                }
                            } else if (beli == daftarMotor.size() + 1) {
                                break;
                            }
                        }
                    } else {
                        System.out.println("(!) Akun tidak ditemukan.");
                    }
                }

            } else if (pilihan == 3) {
                System.out.print("Username baru: "); String un = input.nextLine();
                System.out.print("Password baru: "); String pw = input.nextLine();
                daftarPelanggan.add(new Pelanggan(un, pw));
                System.out.println("✔ Akun berhasil dibuat.");

            } else if (pilihan == 4) {
                System.out.println("Terima kasih telah berkunjung!");
                break;
            }
        }
    }
}