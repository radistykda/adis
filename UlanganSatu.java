import java.util.Scanner;

public class UlanganSatu {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Berat Badan: ");
        double bb = input.nextDouble();
        System.out.println("Tinggi Badan: ");
        double tb = input.nextDouble();
        double bmi = bb/(tb*tb);
        System.out.println("BMI: "+bmi);
    }
    
}
