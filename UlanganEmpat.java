import java.util.Scanner;

public class UlanganEmpat {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("jari-jari: ");
        double r = input.nextDouble();
        System.out.println("Tinggi tabung: ");
        double t = input.nextDouble();
        double phi = 3.14;
        double hasil = phi*(r*r)*t;
        System.out.println("Hasil: "+hasil+"cm3");
    }
    
}
