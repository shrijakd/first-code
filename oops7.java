class Rectangle {
    int length;
    int breadth;

    public void calculateArea() {
        System.out.println("Area of the Rectangular is : " + this.length * this.breadth);
    }
    Rectangle(int length, int breadth) {
        this. length = length;
        this.breadth = breadth;

    }
}
public class oops7 {
    public static void main(String args[]) {
        Rectangle r1 = new Rectangle(10,20);

        r1.calculateArea();
    }
    
}
