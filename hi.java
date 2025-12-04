import java.util.Scanner;

public class hi {
    public static void main(String[] args) {
         Scanner input = new Scanner (System.in);
          System.out.println("Nama Barang 1:");
        String namabarang = input.nextLine();
        System.out.println("Harga Barang 1:");
        int harga = input.nextInt();
           System.out.println("Nama Barang 2:");
        String NamaBarang = input.next();
        System.out.println("Harga Barang 2:");
        int Harga = input.nextInt();
            System.out.println("Nama Barang 3:");
        String namaBarang = input.next();
        System.out.println("Harga Barang 3:");
        int arga = input.nextInt();
         System.out.println("Nominal pembayaran: ");
        int penjumlahan = harga+Harga+arga;

        System.out.println("=============");
        System.out.println("Barang yang dibeli: "+namabarang+", "+NamaBarang+", "+namaBarang);
        System.out.println("Harga: "+harga+" ribu, "+Harga+" ribu, "+arga);
        System.out.println("Jumlah: "+penjumlahan);

       System.out.println("Pembayaran: ");
       int pembayaran = input.nextInt();
       int pengurangan = pembayaran-penjumlahan;
       System.out.println
       ("Kembalian: "+pengurangan);
    }
    }
