import java.util.Scanner;

public class pengulanganWhile {
    public static void main(String[] args) {
         Scanner input = new Scanner (System.in);
         System.out.println("Masukan nilai awal: ");
         int awal = input.nextInt();
         System.out.println("Masukkan nilai akhir: ");
         int akhir = input.nextInt();

         while(awal<=akhir){
            System.out.println("Nama saya Radisty, perulangan ke-"+awal);
            awal++;
         }

    }
    
}
