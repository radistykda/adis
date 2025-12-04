public class menu {
      private String name;
    private double price;
    private int calories;

     public menu() {
name = "fried rice";
price = 45000;
calories = 280;    
}
public menu(String name, double price, int calories){
        this.name = name;
        this.price = price;
        this.calories = calories;
    }
        public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
        public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    public void setCalories(int calories){
        this.calories = calories;
    }
    public void display() {
 System.out.println("Name: "+name);
 System.out.println("price: "+price);
 System.out.println("calories: "+calories);
    }
    
    
}