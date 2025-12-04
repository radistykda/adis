import java.util.Scanner;

public class cobacoba {
    public static void main(String[] args) {
class Adder {
int x;
Adder(int x) {
this.x = x;
}
Adder increment() {
this.x++;
return this;
}
}
Adder a = new Adder(4);
System.out.println(a.increment().x);
}


}