public class students {
    private int studentNumber;
    private String name;
    private int age;
    private double gpa;
    private String major;
    public students(int i, String string, int j, double d, String string2) {
        //TODO Auto-generated constructor stub
    }
    public void Student() {
        studentNumber = 0;
        name = "Radisty";
        age = 18;
        gpa = 4.0;
        major = "computer science";
    }
    public void Student(int studentNumber, String name, int age, double gpa, String major) {
        this.studentNumber = studentNumber;
        this.name = name;
        this.age = age;
        this.gpa = gpa;
        this.major = major;
    }
    public int getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(int studentNumber) {
        this.studentNumber = studentNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }
    public void display() {
        System.out.println("Student Number : " + studentNumber);
        System.out.println("Name           : " + name);
        System.out.println("Age            : " + age);
        System.out.println("GPA            : " + gpa);
        System.out.println("Major          : " + major);
    }
}
