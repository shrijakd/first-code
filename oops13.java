class Test  {

    void display(int a) {
        System.out.println("Integer");
    }

    void display(double a) {
        System.out.println("Double");
    }
}

public class oops13 {
    public static void main(String[] args) {
       Test t = new Test();

        t.display(10);
        t.display(10.5);
        t.display('A');
    }
}
    

