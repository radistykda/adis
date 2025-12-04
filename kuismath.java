import java.util.Random;
import java.util.Scanner;

public class kuismath {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        while (true) {

            int a = rand.nextInt(20) + 1;
            int b = rand.nextInt(20) + 1;

            int op = rand.nextInt(3);

            int hasil = 0;
            String operator = "";

            if (op == 0) {
                operator = "*";
                hasil = a * b;
            } else if (op == 1) {
                operator = "/";
                a = a * b;
                hasil = a / b;
            } else {
                operator = "%";
                hasil = a % b;
            }

            System.out.print(a + " " + operator + " " + b + " = ");
            int jawaban = input.nextInt();

            if (jawaban == hasil) {
                System.out.println("Benar!");
            } else {
                System.out.println("Salah! Jawaban yang benar adalah: " + hasil);
            }

            System.out.print("Lanjut kuis? (y/n): ");
            char lanjut = input.next().charAt(0);

            if (lanjut == 'n' || lanjut == 'N') {
                System.out.println("Kuis dihentikan. Terima kasih!");
                break;
            }

            System.out.println();
        }
    }
}
