import java.util.Scanner;

public class bilanganprima {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan sebuah bilangan: ");
        int angka = input.nextInt();

        boolean prima = true;

        if (angka <= 1) {
            prima = false;
        } else {
            for (int i = 2; i < angka; i++) {
                if (angka % i == 0) {
                    prima = false;
                    break;
                }
            }
        }

        if (prima) {
            System.out.println(angka + " adalah bilangan prima.");
        } else {
            System.out.println(angka + " bukan bilangan prima.");
            input.close();
        }
    }
}
