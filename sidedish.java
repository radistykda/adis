public class sidedish extends menu {
    public String size;
    public String type;

    public sidedish(String n, double p, int c) {
        super();
        size = "large";
        type = "desserts";

    }

    public sidedish(String n, double p, int c, String sz, String t) {
        super(n, p, c);
        size = sz;
        type = t;
    }

    public sidedish() {
    }

    public String getSize() {
        return size;
    }

    public String getType() {
        return type;
    }

    public void print() {
        super.display();
        System.out.println("Portion size: " + size);
        System.out.println("type of sidedish: " + type);
    }
}