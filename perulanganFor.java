import java.util.Scanner;

public class perulanganFor {
    public static void main(String[] args) {
        // for (int i = 100; i >= 60; i-=3) {
        //     System.out.println(i);
        // }

        Scanner input = new Scanner (System.in);
        boolean kondisi = true;
        int counter = 0;

        while (kondisi){
            System.out.println("Masukan pilihan (iya/tidak)");
            String pilihan = input.next();

            if (pilihan.equalsIgnoreCase("tidak")){
                kondisi = false;

            }

            counter++;
        }
            System.out.println("program berulang sebanyak "+counter+" kali");
            }
        }
