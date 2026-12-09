class Calculator {

    void Multiply(int a, int b) {
        System.out.println(a*b);
    }

    void Multiply(int a, int b, int c) {
        System.out.println(a*b*c);
    }

    void Multiply(double a, double b, double c) {
        System.out.println(a*b*c);
    }
}
public class Poly1 {
    public static void main(String args[]) {
        Calculator c1 = new Calculator();

        c1.Multiply(10, 20);
        c1.Multiply(10, 20, 30);
        c1.Multiply(10.5, 20.5, 30.0);

    }
    
}
