public class himoklet {
    public static void main(String[] args) {

        for (int i = 50; i >= 1; i--) {
            System.out.print(i + ". ");

            if (i == 1) {
                System.out.println("saya senang");
            } else if (i % 3 == 0) {
                System.out.println("saya anak moklet");
            } else if (i % 3 == 2) {
                System.out.println("saya anak wikusama");
            } else {
                System.out.println("saya angkatan 33");
            }
        }
    }
}
