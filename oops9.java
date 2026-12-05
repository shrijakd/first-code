class Employee {
    int id;
    String name;
    int salary;

    public void employeeDetails() {
        System.out.println(this.id);
        System.out.println(this.name);
        System.out.println(this.salary);
    }

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

}
public class oops9 {
    public static void main(String args[]) {
        Employee e1 = new Employee(1, "Viaksh", 60000);
        Employee e2 = new Employee(2, "Rajat", 700000);
        Employee e3 = new Employee(3, "Vineet", 300000);

        e1.employeeDetails();
        e2.employeeDetails();
        e3.employeeDetails();
    }
    
}
