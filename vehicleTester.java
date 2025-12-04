public class vehicleTester {
    public static void main(String[] args) {
        //membuat object dari class vehicle
        vehicle car = new vehicle();
        car.display();

        vehicle bus = new vehicle("Mercy",50,8, "Micro Bus");
        bus.display();

      vehicle truck = new vehicle ("Hino", 30, 10, "Pick-up");
      truck.display();
      
      Car sedan = new Car();
      sedan.print();

      Bus buzz = new Bus();
      buzz.print();
}
}