import java.util.Scanner;

public class InputanData {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Masukan Nama Siswa");
        String namaSiswa = input.nextLine();
        System.out.println("Masukan Usia");
        int usia = input.nextInt();


        System.out.println("=============");
        System.out.println("Nama: "+namaSiswa);
        System.out.println("Usia: "+usia+" Tahun");
    }
}
