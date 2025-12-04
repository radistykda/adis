import java.util.Scanner;

public class coba {
    public static void main(String[] args) {
     Scanner input = new Scanner (System.in);
     System.out.println("===Hitung Luas Lingkaran===");
     System.out.println("R=");
     double ruas = input.nextDouble();
     double phi = 3.14;
     double hasil = phi*ruas*ruas;
     System.out.println("Hasil: "+hasil+"cm2");
    }
}
