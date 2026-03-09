public class Transaksi {
    Motor motor;
    Pelanggan pelanggan;
    int jumlah;

    Transaksi(Motor motor, Pelanggan pelanggan, int jumlah) {
        this.motor = motor;
        this.pelanggan = pelanggan;
        this.jumlah = jumlah;
    }
}