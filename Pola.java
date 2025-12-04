import java.util.Scanner;

public class Pola {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Jumlah baris: ");
        int baris = input.nextInt();

        for (int i = 0; i < baris; i++) {
            for (int j = baris - i; j > 1; j--) {
                System.out.print(" ");
            }

            for (int k = 0; k < (2 * i + 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
