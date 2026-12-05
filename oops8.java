class Car {
    String brand;
    int price;

    public void carDetails() {
        System.out.println("Brand of this car is : " + this.brand + " and price is : " + this.price);

    }

    Car() {

    }
}
public class oops8 {
    public static void main(String args[]) {
        Car c1 = new Car();
        c1.brand = "Thar";
        c1.price = 40000000;

        Car c2 = new Car();
        c2.brand = "BMW";
        c2.price = 50000000;

        c1.carDetails();
        c2.carDetails();
    }
    
}
