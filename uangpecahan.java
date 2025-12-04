import java.util.Scanner;

public class uangpecahan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah uang (rupiah): ");
        int uang = input.nextInt();

        int[] pecahan = { 100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 100 };

        for (int p : pecahan) {
            int duit = uang / p;
            if (duit > 0) {
                System.out.println(duit + " uang " + p);
            }
            uang = uang % p;

            input.close();
        }
    }
}
