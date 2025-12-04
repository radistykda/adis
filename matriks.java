public class matriks {
    public static void main(String[] args) {
        int matriksA[][] = {
                { 2, 3 },
                { 4, 1 }
        };

        int matriksB[][] = {
                { -4, 2 },
                { 5, 3 }
        };

        System.out.println("Matriks A");
        for (int i = 0; i < matriksA.length; i++) {
            for (int j = 0; j < matriksB.length; j++) {
                System.out.print(matriksA[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Matriks B");
        for (int i = 0; i < matriksB.length; i++) {
            for (int j = 0; j < matriksB.length; j++) {
                System.out.print(matriksB[i][j]+" ");
                
            }
            System.out.println();
        }
        System.out.println("==============================");
        System.out.println("pem=njumlahan matriks A+B");
        for (int i = 0; i < matriksB.length; i++) {
            for (int j = 0; j < matriksB.length; j++) {
                System.out.print(matriksA[i][j]+matriksB[i][j]+" ");
                
            }
            System.out.println();
            
        }

    }

}