import java.util.HashMap;
import java.util.Scanner;

public class frekuensielemen {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah elemen: ");
        int n = input.nextInt();
        int[] array = new int[n];
        System.out.println("Masukkan elemen-elemen array:");
        for (int i = 0; i < n; i++) {
            array[i] = input.nextInt();
        }

        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int x : array) {
            freq.put(x, freq.getOrDefault(x, 0) + 1);
        }

        boolean printed;
        for (int i = 0; i < n; i++) {
            int value = array[i];
            printed = false;
            for (int j = 0; j < i; j++) {
                if (array[j] == value) {
                    printed = true;
                    break;
                }
            }
            if (!printed) {
                System.out.println(value + " muncul " + freq.get(value) + " kali");
            }
        }
    }
}