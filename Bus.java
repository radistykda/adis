public class Bus extends vehicle {
     public int PassangerCapasity;
     public String Route;

    public Bus(){
        super();
        PassangerCapasity = 12;
        Route = "Malang-Surabaya";
    }

    public Bus(String m, int mpg, int w, String t, int p, String r){
        super(m, mpg, w, t);
        PassangerCapasity = p;
        Route = r;
    }

    public int getPassangerCapasity(){
        return PassangerCapasity;
    }
    public String getRoute(){
        return Route;
    }

    public void print() {
        super.display();
        System.out.println("Passanger  Capasity: " + PassangerCapasity);
        System.out.println("Rute: "+Route);
    }
    
}
