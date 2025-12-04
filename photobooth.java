import java.util.Scanner;

public class photobooth {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah paket: ");
        int n = input.nextInt();
        input.nextLine();

        String[] namaPaket = new String[n];
        int[] biayaProduksi = new int[n];
        int[] hargaJual = new int[n];
        int[] jumlahEvent = new int[n];

        int[] totalBiaya = new int[n];
        int[] totalPendapatan = new int[n];
        int[] labaRugi = new int[n];
        String[] status = new String[n];

        int totalKeseluruhan = 0;
        int maxLaba = Integer.MIN_VALUE;
        int indexMax = -1;

        for (int i = 0; i < n; i++) {
            System.out.println("=== Paket ke-" + (i + 1) + " ===");

            System.out.print("Nama paket: ");
            namaPaket[i] = input.nextLine();

            System.out.print("Biaya produksi per event: ");
            biayaProduksi[i] = input.nextInt();

            System.out.print("Harga jual per event: ");
            hargaJual[i] = input.nextInt();

            System.out.print("Jumlah event terjual: ");
            jumlahEvent[i] = input.nextInt();
            input.nextLine();

            totalBiaya[i] = biayaProduksi[i] * jumlahEvent[i];
            totalPendapatan[i] = hargaJual[i] * jumlahEvent[i];
            labaRugi[i] = totalPendapatan[i] - totalBiaya[i];

            if (labaRugi[i] > 0)
                status[i] = "Laba";
            else if (labaRugi[i] < 0)
                status[i] = "Rugi";
            else
                status[i] = "Impas";

            totalKeseluruhan += labaRugi[i];

            if (labaRugi[i] > maxLaba) {
                maxLaba = labaRugi[i];
                indexMax = i;
            }
        }

        System.out.println("---------------------------------------------------------------");
        System.out.println("Nama Paket | Total Biaya | Total Pendapatan | Laba/Rugi | Status");
        System.out.println("---------------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-12s | Rp%-10d | Rp%-14d | Rp%-9d | %s",
                    namaPaket[i], totalBiaya[i], totalPendapatan[i], labaRugi[i], status[i]);
        }

        System.out.println("---------------------------------------------------------------");
        System.out.println("Total Laba/Rugi Keseluruhan: Rp" + totalKeseluruhan);
        System.out.println("Paket dengan Laba Tertinggi: "
                + namaPaket[indexMax] + " (Rp" + maxLaba + ")");
    }
}
