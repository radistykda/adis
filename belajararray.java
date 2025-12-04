public class belajararray {
    public static void main(String[] args) {
        String namaSiswaXR8[]={"Arjuna", "Atha", "Azka Azzam", "Azka Rullah", "Baihaqqi"};
        String[] ekskul={"badminton", "futsal", "basket"};
        String alamat[]={"Malang", "Surabaya", "Jember", "Tuban"};
        char jeniskelamin[]=new char [1];
        jeniskelamin[0]='P';
        jeniskelamin[1]='L';

        System.out.println(jeniskelamin[0]);
        System.out.println(jeniskelamin[1]);
        System.out.println("ekskul: " + ekskul);
        System.out.println("alamat" + alamat);

        System.out.println("List Nama Siswa R8");
        for (int i = 0; i < namaSiswaXR8.length; i++) {
            System.out.println(namaSiswaXR8[i]);
            
        }

    }
   
}
