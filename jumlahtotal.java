import java.util.Scanner;

public class jumlahtotal {
     public static void main(String[] args) {
         Scanner input = new Scanner (System.in);
         System.out.println("Masukan nilai awal: ");
         int awal = input.nextInt();
         System.out.println("Masukkan nilai akhir: ");
         int akhir = input.nextInt();
         int temp=0;

         while(awal<=akhir){
            System.out.println(awal);
            temp+=awal;
            awal++;
         }
          System.out.println();
        System.out.print("total deret tersebut adalah " + temp );
    }
}
