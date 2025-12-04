public class arraypeliharaan {
      public static void main(String[] args) {
        String namapeliharaan[]={"Lolly", "Luna", "Dino", "Tam Tam", "Louis", "Leon", "Cupcake"};

        System.out.println("list nama peliharaan");
        for (int i = 0; i < namapeliharaan.length; i++) {
            if (namapeliharaan[i].length()>4){
            System.out.println((i + 1) + "." + namapeliharaan[i]);
            }
            
        }

    }
}
