import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Motor> daftarMotor = new ArrayList<>();
        ArrayList<Pelanggan> daftarPelanggan = new ArrayList<>();

        int pilihan;

        do {

            System.out.println("\n=== SISTEM PENJUALAN MOTOR ===");
            System.out.println("1. Login Admin");
            System.out.println("2. Login Pelanggan");
            System.out.println("3. Daftar Pelanggan");
            System.out.println("4. Exit");

            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:

                    int menuAdmin;

                    do {

                        System.out.println("\n=== MENU ADMIN ===");
                        System.out.println("1. Tambah Motor");
                        System.out.println("2. Lihat Motor");
                        System.out.println("3. Hapus Motor");
                        System.out.println("4. Kembali");

                        System.out.print("Pilih: ");
                        menuAdmin = input.nextInt();
                        input.nextLine();

                        switch (menuAdmin) {

                            case 1:

                                System.out.print("Merk motor: ");
                                String merk = input.nextLine();

                                System.out.print("Harga motor: ");
                                int harga = input.nextInt();
                                input.nextLine();

                                daftarMotor.add(new Motor(merk, harga));

                                System.out.println("Motor berhasil ditambahkan!");
                                break;

                            case 2:

                                for (int i = 0; i < daftarMotor.size(); i++) {

                                    System.out.println("\nIndex : " + i);
                                    daftarMotor.get(i).tampilMotor();
                                }

                                break;

                            case 3:

                                System.out.print("Index motor yang dihapus: ");
                                int index = input.nextInt();

                                daftarMotor.remove(index);

                                System.out.println("Motor berhasil dihapus!");
                                break;

                        }

                    } while (menuAdmin != 4);

                    break;

                case 2:

                    System.out.print("Username: ");
                    String user = input.nextLine();

                    System.out.print("Password: ");
                    String pass = input.nextLine();

                    boolean login = false;

                    for (Pelanggan p : daftarPelanggan) {

                        if (p.username.equals(user) && p.password.equals(pass)) {
                            login = true;
                        }
                    }

                    if (login) {

                        System.out.println("Login berhasil!");

                        System.out.println("\n=== DAFTAR MOTOR ===");

                        for (int i = 0; i < daftarMotor.size(); i++) {

                            System.out.println("\nIndex : " + i);
                            daftarMotor.get(i).tampilMotor();
                        }

                        System.out.print("\nPilih motor: ");
                        int pilihMotor = input.nextInt();
                        input.nextLine();

                        System.out.println("Motor berhasil dipilih!");

                    } else {

                        System.out.println("Login gagal!");
                    }

                    break;

                case 3:

                    System.out.print("Username baru: ");
                    String username = input.nextLine();

                    System.out.print("Password baru: ");
                    String password = input.nextLine();

                    daftarPelanggan.add(new Pelanggan(username, password));

                    System.out.println("Akun berhasil dibuat!");

                    break;

            }

        } while (pilihan != 4);

        System.out.println("Program selesai");

    }
}