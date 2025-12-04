import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class tebakangka {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        int angkaBenar = rand.nextInt(100) + 1;
        ArrayList<Integer> riwayatTebakan = new ArrayList<>();

        int tebakan = 0;

        System.out.println("===== PERMAINAN TEBAK ANGKA =====");
        System.out.println("Saya sudah memilih angka 1-100. Coba tebak!");

        while (tebakan != angkaBenar) {
            System.out.print("Masukkan tebakan Anda: ");
            tebakan = input.nextInt();

            riwayatTebakan.add(tebakan);

            if (tebakan > angkaBenar) {
                System.out.println("Tebakan terlalu tinggi!");
            } else if (tebakan < angkaBenar) {
                System.out.println("Tebakan terlalu rendah!");
            } else {
                System.out.println("Anda menebak dengan benar!");
            }
        }

        System.out.println("Riwayat tebakan Anda:");
        for (int angka : riwayatTebakan) {
            System.out.print(angka + " ");
        }
    }
}
