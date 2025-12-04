public class Car extends vehicle{
    public int numberOfDoors;

    public Car(){
        super();
        numberOfDoors = 4;
    }

    public Car(String m, int mpg, int w, String t, int d){
        super(m, mpg, w, t);
        numberOfDoors = d;
    }

    public int getnumberOfDoors(){
        return numberOfDoors;
    }

    public void print() {
        super.display();
        System.out.println("Doors: " + numberOfDoors);
    }
}
