class Payment {
    void pay(int a) {
        System.out.println("Amount : " + a);
    }

    void pay(double b) {
        System.out.println("Amount in decimal : " + b);

    }

    void pay(Double a, String Paymentmethod) {
        System.out.println("Amount : " + a);
        System.out.println("Payment Method : " + Paymentmethod);
    }
    
}


public class poly3 {
    public static void main(String[] args) {
        Payment p1 = new Payment();

        p1.pay(10);
        System.out.println("------------------");

        p1.pay(10.0);
        System.out.println("-----------------");

        p1.pay(5000.0, "UPI");


        
    }
    
}
