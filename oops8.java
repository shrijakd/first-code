class Car {
    String brand;
    int price;

    public void carDetails() {
        System.out.println("Brand of this car is : " + this.brand + " and price is : " + this.price);

    }

    Car(String brand, int price) {
        this.brand = brand;
        this.price = price;

    }
}
public class oops8 {
    public static void main(String args[]) {
        Car c1 = new Car("Scorpio", 300000);
        Car c2 = new Car("BMW", 5000000);

        c1.carDetails();
        c2.carDetails();
    }
    
}
