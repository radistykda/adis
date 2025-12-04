import java.util.Scanner;

public class bikinapaya {
    public static void main(String[] args) {
         Scanner input = new Scanner (System.in);
          System.out.println("===Hitung Volume Tabung===");
     System.out.print("Jari-jari=");
     double ruas = input.nextDouble();
     System.out.print("Tinggi=");
     double tinggi = input.nextDouble();
     double pi = Math.PI;
     double hasil = pi*ruas*ruas*tinggi;
     int hasil2 = (int) hasil;
     System.out.println("Hasil: "+hasil2+" cm3");
    }

    }

    