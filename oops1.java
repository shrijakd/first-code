class  Car {
    String brand;
    int speed;

    public void showInfo() {
        System.out.println ("Brand of this car is " + brand + " and speed is : " + speed);
    }
}
public class oops1 {
    public static void main(String args[]) {
        Car car1 = new Car();
        car1.brand = "Thar";
        car1.speed = 1000;

        Car car2 = new Car();
        car2.brand = "BMW";
        car2.speed = 2000;

        car1.showInfo();
        car2.showInfo();

    }
}
