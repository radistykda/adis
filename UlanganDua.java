import java.util.Scanner;

public class UlanganDua {
    public static void main(String[] args) {
    Scanner input = new Scanner (System.in);

    double sewa = 75.000;
    System.out.println("Jumlah hari sewa motor: ");
    double hari = input.nextDouble();
    double total = sewa*hari;
    System.out.println("Total biaya: Rp. "+total);

}
}
