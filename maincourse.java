public class maincourse extends menu{
     public String servingstyle;
     public int spicelvl;

    public maincourse(){
        super();
        servingstyle = "fried";
        spicelvl = 5;
    
}

 public maincourse(String n, double p, int c, String s, int sl){
        // super(n, p, c);
        servingstyle = s;
        spicelvl = sl;
    }
    public String getServingstyle(){
        return servingstyle;
    }
     public int getSpicelvl(){
        return spicelvl;
     }

    public void print() {
        super.display();
        System.out.println("serving style: " + servingstyle);
        System.out.println("Spice level: "+spicelvl);
    }
}
