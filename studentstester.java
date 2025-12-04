public class studentstester {
    public static void main(String[] args) {
 
        students s1 = new students(0, null, 0, 0, null);
        System.out.println("=== Student 1 (Default Constructor) ===");
        s1.display();

        students s2 = new students(101, "Andi", 20, 3.75, "Computer Science");
        System.out.println("\n=== Student 2 (Constructor with Parameters) ===");
        s2.display();

        s1.setStudentNumber(102);
        s1.setName("Budi");
        s1.setAge(21);
        s1.setGpa(3.85);
        s1.setMajor("Information Systems");

        System.out.println("\n=== Student 1 (After Update with Setter) ===");
        s1.display();
    }
}
