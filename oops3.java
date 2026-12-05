class Student {
    String name;
    int age;

    public void printInfo() {
        System.out.println(this.name);
        System.out.println(this.age);
    }

    Student() {
        System.out.println("This is Constructor");
    }
}
public class oops3 {
    public static void main(String args[]) {
        Student s1 = new Student();
        s1.name = "Ankit";
        s1.age = 30;

        s1.printInfo();
    }
    
}
