class Addmission {
    int id;
    String name;
    int age;
    String gender;

    public void showinfo() {
        System.out.println("Id : " + id);
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Gender : " + gender);
    }
}
public class oops2 {
    public static void main(String args[]) {
        Addmission a1 = new Addmission();
        a1.id = 01;
        a1.name = "Twinkle";
        a1. age = 25;
        a1.gender = "Female";

        Addmission a2 = new Addmission();
        a2.id = 02;
        a2.name = "Chirag";
        a2.age = 26;
        a2.gender = "Male";

        a1.showinfo();
        a2.showinfo();
    }
    
}
