import java.util.Scanner;

public class tabungukl {
    static double hitungVolume(double jariJari, double tinggi) {
        double volume = Math.PI * jariJari * jariJari * tinggi;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double r, t, hasil;

        System.out.print("masukkan jari-jari tabung: ");
        r = input.nextDouble();

        System.out.print("masukkan tinggi tabung: ");
        t = input.nextDouble();

        hasil = hitungVolume(r, t);

        System.out.println("Volume tabung = " + hasil + " cm³");

        input.close();
    }
}