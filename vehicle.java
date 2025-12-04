public class vehicle {
    //property/variabel;
    private String make;
    private int milespergallon;
    private int numberofwheels;
    private String type;

    //constructor default--> nama sama dengan nama kelas
    public vehicle() {
make = "Nissan";
milespergallon = 25;
numberofwheels = 4;
type = "Sedan";
    }
    //constructor dengan parameter
    public vehicle(String make, int milespergallon, int numberofwheels, String type){
        this.make = make;
        this.milespergallon = milespergallon;
        this.numberofwheels = numberofwheels;
        this.type = type;
    }

    //getter dan setter
    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }
    
//method
public void display() {
 System.out.println("make: "+make);
 System.out.println("miles per gallon: "+milespergallon);
 System.out.println("number of wheels: "+numberofwheels);
 System.out.println("type: "+type);
}
}
