class Student {
    String name;
    int age;
    String course;

    public void printInfo() {
        System.out.println(this.name + " is " + this.age + " years old and is enrolled in " + this.course);

    }
}
public class oops6 {
    public static void main(String args[]) {
        Student s1 = new Student();
        s1.name = "Akriti";
        s1.age = 15;
        s1.course = "Data Science";

        Student s2 = new Student();
        s2.name = "Subham";
        s2.age = 20;
        s2.course = "Object Oriented Programming";

        s1.printInfo();
        s2.printInfo();
    }
}
