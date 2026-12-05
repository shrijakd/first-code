import java.util.*;
public class var7 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
           int i = sc.nextInt();
           if (i % 2 == 0) {
               System.out.println("This is an Even Number");
            } else {
              System.out.println("This is a Odd Number");
            }
        }
    }
}
