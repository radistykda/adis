public class menutester {
  public static void main(String[] args) {
    menu main = new menu();
    main.display();
    System.out.println("====================================");
    menu dessert = new menu("creme brulee", 50000, 235);
    dessert.display();
    System.out.println("====================================");
    menu beverage = new menu("matcha latte", 35000, 135);
    beverage.display();
    System.out.println("====================================");
    maincourse maincourse = new maincourse("fried rice", 30000, 300, "fried", 0);
    maincourse.print();
    System.out.println("====================================");
    sidedish desserts = new sidedish("orange", 10000.0, 60, "reguler", "drink");
    desserts.print();
    System.out.println("======================================");
    sidedish grape = new sidedish( "grape", 25000, 50, "normal", "fruit");
    grape.print();
    System.out.println("====================================");
    beverage americano = new beverage("americano", 25000, 50, "venti","drink","normal", "strong");
    americano.print();
    System.out.println("====================================");
    dessert tiramisu = new dessert("tiramisu", 45000, 350, "medium", "dessert", "coffee, cream", "cocoa powder");
    tiramisu.print();
  }

}
