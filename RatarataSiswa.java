import java.util.Scanner;

public class RatarataSiswa{
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("Masukan jumlah siswa: ");
        int jumlahsis = input .nextInt();
        int awal = 1;
        int nilai, temp=0;
            
        while (awal<=jumlahsis){
            System.out.print("Nilai siswa "+awal+": ");
            nilai = input.nextInt();
            temp +=nilai;
            awal++;
        }

        double rata=temp/jumlahsis;
        System.out.println("rata-rata nilai dengan jumlah siswa "+jumlahsis+ " adalah "+rata);
    }
    
}
