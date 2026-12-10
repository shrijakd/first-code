class Student {
    String name;
    int age;
    double marks;

    // method overloading
    void Display(String name) {
        System.out.println("Name : " + this.name);
    }

    //Method Overloading
    void Display(String name, int age) {
        System.out.println("Name : " + this.name);
        System.out.println("Age : " + this.age);
    }

    // Method overloading
    void Display(String name, int age, double marks) {
        System.out.println("Name : " + this.name);
        System.out.println("Age : " + this.age);
        System.out.println("Marks : " + this.marks);
    }

    // Constructor Overloading
    Student(String name) {
       this.name = name;
    }

    // Constructor overloading
    Student(String name, int age) {
        this.name = name;
        this.age = age; 
    }


    // Constructor overloading
    Student(String name, int age, double marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }


}

public class poly2 {
    public static void main(String[] args) {
        Student s1 = new Student("Shrija");
        Student s2 = new Student("Twinkle", 25);
        Student s3 = new Student("softy", 26, 99.5);

        s1.Display(s1.name);
        System.out.println("------------------");

        s2.Display(s2.name, s2.age);
        System.out.println("------------------");

        s3.Display(s3.name, s3.age, s3.marks);
        
    }
    
}
