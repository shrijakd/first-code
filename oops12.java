class BankAccount {
    String holdername;
    double balance;


    public void showbalance() {
        //System.out.printf("Holder name: %s Balance: %.2f%n", holdername, balance);
        System.out.println("Holder name: " + holdername + " Balance: " + balance);
    }
}
public class oops12 {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount();
        acc1.holdername = "shrija";
        acc1.balance = 50000000;

        BankAccount acc2 = new BankAccount();
        acc2.holdername = "Twinkle";
        acc2.balance = 1234.5;

        acc1.showbalance();
        acc2.showbalance();
    }
    
}
