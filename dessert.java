public class dessert extends sidedish {
    public String flavor;
    public String toppings;

    public dessert() {
        super();
        flavor = "custard";
        toppings = "burnt sugar";
    }
       public dessert(String n, double p, int c, String sz, String t, String f, String tp) {
        super(n, p, c, sz, t);
        flavor = f;
        toppings = tp;
    }
     public String getFlavor() {
        return flavor;
    }

    public String getToppings() {
        return toppings;
    }

    public void print() {
        super.display();
        System.out.println("Flavor: " + flavor);
        System.out.println("Toppings:" + toppings);
    }
}
 