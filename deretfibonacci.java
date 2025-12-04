import java.util.Scanner;

public class deretfibonacci {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah elemen Fibonacci: ");
        int n = input.nextInt();
        int a = 0, b = 1;
        int ganjil = 0, genap = 0;

        System.out.println("Deret Fibonacci:");
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            if (a % 2 == 0) {
                genap++;
            } else {
                ganjil++;
            }
            int next = a + b;
            a = b;
            b = next;
        }

        System.out.println("-----------------------------------");
        System.out.println("Jumlah bilangan genap : " + genap);
        System.out.println("Jumlah bilangan ganjil: " + ganjil);
    }
}
