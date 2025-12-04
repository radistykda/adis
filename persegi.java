import java.util.Scanner;

public class persegi {
    static void luaspersegi() {
        double luas, sisi = 5;
        luas = sisi * sisi;
        System.out.println("hasil luas persegi (sisi = 5cm): " + luas);
    }

    static double kelilingpersegi(double Sisi) {
        double keliling = 4 * Sisi;
        return keliling;
    }

    public static void main(String[] args) {
        luaspersegi();
        Scanner input = new Scanner(System.in);
        double s, hasil;
        System.out.println("masukan panjang sisi: ");
        s = input.nextDouble();

        hasil = kelilingpersegi(s);

        System.out.println("hasil: " + hasil);

        input.close();

    }
}
