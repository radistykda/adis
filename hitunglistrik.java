import java.util.Scanner;

public class hitunglistrik {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan nama pelanggan: ");
        String nama = input.nextLine();
        System.out.println("Masukkan jumlah kWh yang digunakan: ");
        int kWh = input.nextInt();
        System.out.println("Masukkan golongan listrik (A/B/C): ");
        char golongan = input.next().charAt(0);

        int hargakwh = 0;

        switch (golongan) {
            case 'A':
            case 'a':
                hargakwh = 1200;
                break;
            case 'B':
            case 'b':
                hargakwh = 1500;
                break;
            case 'C':
            case 'c':
                hargakwh = 1800;
                break;
            default:
                System.out.println("Golongan tidak valid.");
                return;
        }
        double totalawal = kWh * hargakwh;
        double totalakhir = totalawal;
        if (kWh > 500) {
            double pajak = totalawal * 0.1;
            totalakhir += pajak;
        }
        System.out.println("Nama Pelanggan: " + nama);
        System.out.println("Jumlah kWh yang digunakan: " + kWh);
        System.out.println("Golongan Listrik: " + golongan);
        System.out.println("Total tagihan sebelum pajak : Rp" + totalawal);
        System.out.println("Total tagihan setelah pajak : Rp" + totalakhir);
    }

}
