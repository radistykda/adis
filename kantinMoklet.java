import java.util.Scanner;

public class kantinMoklet {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String namamenu=null, pilihan;
        int harga=0, jumlah;
        double kembalian, total, diskon = 0, bayar, temptotal=0;
        boolean beli = true;

        System.out.println("List Kantin Moklet: (Diskon 5% jika pembelian > 50000)\r\n" + //
                "1. GadoGado (9500)\r\n" + //
                "2. Ayam Geprek (13000)\r\n" + //
                "3. Soto (15500)\r\n" + //
                "4. Mie Ayam (8000)\r\n" + //
                "5. Snack Basreng (5000)\r\n" + //
                "=============================");

                do{
        System.out.println("Masukan pilihan: ");
        int menu = input.nextInt();
        switch (menu) {
            case 1:
                namamenu = "Gado Gado";
                harga = 9500;
                break;
            case 2:
                namamenu = "ayam geprek";
                harga = 13000;
                break;
            case 3:
                namamenu = "soto";
                harga = 15500;
                break;
            case 4:
                namamenu = "mie ayam";
                harga = 8000;
                break;
            case 5:
                namamenu = "basreng";
                harga = 5000;
                break;

        }
        System.out.println("Jumlah " + namamenu + ": ");
        jumlah = input.nextInt();
        total = harga * jumlah;
        temptotal -=total;
        
        System.out.println("apakah beli lagi? (iya/tidak)");
        pilihan = input.next();
        if (pilihan.equalsIgnoreCase("tidak")){
            beli = false;
        }
        
    }while (beli);

        if(temptotal > 50000) {
            diskon = (0.05 * total);
            System.out.println("selamat! Anda mendapat diskon 5% sebesar " + diskon);
        }
        temptotal -= diskon;
        System.out.println("Harga akhir: " + temptotal);
        System.out.println("Nominal pembayaran: ");
        bayar = input.nextDouble();
        kembalian = bayar - temptotal;
        System.out.println("kembalian: " + kembalian);
        System.out.println("Terima kasih");
    }
}