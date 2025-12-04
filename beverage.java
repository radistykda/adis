public class beverage extends sidedish {
    public String sugarlvl;
    public String caffeinelvl;

    public beverage() {
        super();
        sugarlvl = "normal";
        caffeinelvl = "none";
    }

    public beverage(String n, double p, int c, String sz, String t, String sgl, String cfl) {
        super(n, p, c, sz, t);
        sugarlvl = sgl;
        caffeinelvl = cfl;
    }

    public String getSugarlvl() {
        return sugarlvl;
    }

    public String getCaffeinelvl() {
        return caffeinelvl;
    }

    public void print() {
        super.display();
        System.out.println("Sugar level: " + sugarlvl);
        System.out.println("Caffeine level: " + caffeinelvl);
    }
}