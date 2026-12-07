class Mobile {
    String brand;
    String Model;
    int price;

    public void mobileDetails() {
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + Model);
        System.out.println("Price : " + price);

    }

    Mobile(String b, String m, int p) {
        brand = b;
        Model = m;
        price = p;
    }

}
public class oops11 {
    public static void main(String args[]) {
        Mobile m1 = new Mobile("Sumsung", "S23 Ultra", 300000);

        m1.mobileDetails();
    }
    
}
