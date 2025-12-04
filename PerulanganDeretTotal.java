import java.util.Scanner;

public class PerulanganDeretTotal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int awal, akhir, temp = 0;
        System.out.print("Nilai awal: ");
        awal = input.nextInt();
        System.out.print("Nilai akhir: ");
        akhir = input.nextInt();
        for (int i = awal; i <= akhir; i += 2) {
            System.out.print(i + ", ");
            temp += i;
        }
        System.out.println();
        System.out.print("total deret tersebut adalah " + temp);
    }
}
