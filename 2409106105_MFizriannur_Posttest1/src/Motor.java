public class Motor {

    String merk;
    int harga;

    Motor(String merk, int harga) {
        this.merk = merk;
        this.harga = harga;
    }

    void tampilMotor() {
        System.out.println("Merk  : " + merk);
        System.out.println("Harga : " + harga);
    }
}