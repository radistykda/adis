public class arraymatapelajaran {
      public static void main(String[] args) {
        String listmapel[]={"B. Indo", "RPL", "B. Jawa", "UI/UX", "PJOK", "Desain Grafis"};

        System.out.println("list mata pelajaran SMK Telkom Malang");
        for (int i = 0; i < listmapel.length; i++) {
            System.out.println((i + 1) + "." + listmapel[i]);
            
        }

    }
}
