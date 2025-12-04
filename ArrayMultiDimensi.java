public class ArrayMultiDimensi {
    public static void main(String[] args) {
        String barang [][]={
            {"buku", "ATK", "25000"},
            {"laptop", "elektronik", "4000000"},
            {"spidol", "ATK", "5000"},
            {"gunting", "ATK", "7000"}
        };
        for (int i = 0; i < barang.length; i++) {
            System.out.println((i+1) + "." + barang[i][0] + ", jenis: " + barang[i][1] + ", harga: " + barang[i][2]);    
        }
        System.out.println();
    }
    
}
