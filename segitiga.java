import java.util.Scanner;

public class segitiga {
    public static void main(String[] args) {
     Scanner input = new Scanner (System.in);
     System.out.println("===Hitung Luas Segitiga===");
     System.out.println("Alas=");
     double alas = input.nextDouble();
     System.out.println("Tinggi=");
     double tinggi = input.nextDouble();
     double set = 1/2;
     double hasil = set*alas*tinggi;
     System.out.println("Hasil: "+hasil+"cm2");
    }
    
}
