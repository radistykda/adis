import java.util.Scanner;

public class VolumeTabung {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan jari-jari tabung: ");
        double jariJari = scanner.nextDouble();

        System.out.print("Masukkan tinggi tabung: ");
        double tinggi = scanner.nextDouble();

        double volume = hitungVolumeTabung(jariJari, tinggi);

        System.out.println("Volume tabung adalah: " + volume);

        scanner.close();
    }

    public static double hitungVolumeTabung(double jariJari, double tinggi) {
        return Math.PI * Math.pow(jariJari, 2) * tinggi;
    }
}