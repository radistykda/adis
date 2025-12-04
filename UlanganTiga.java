import java.util.Scanner;

public class UlanganTiga {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Berapa Rupiah?");
        double rupiah = input.nextDouble();
        double hasil = rupiah/15.000;
        System.out.println("Rupiah dalam dollar: "+hasil);
    }
    
}
