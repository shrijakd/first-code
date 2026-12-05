import java.util.*;
public class array9 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter your array Size : ");
            int size = sc.nextInt();
            int number[] = new int[size];

            //input
            System.out.println("Enter you array elements : ");
            for(int i = 0; i < number.length; i ++) {
                number[i] = sc.nextInt();
            }

            //output
            int largest = number[0];
            int secondLargest = number[0];
            for(int i = 1; i < number.length; i++) {
                //System.out.println("on the index ith value is : " + number[i]);
                if (number[i] > largest) {
                    secondLargest = largest;
                    largest = number[i];
                }
                else if (number[i] > secondLargest && number[i] != largest) {
                        secondLargest = number[i];
                }
            }

            System.out.print("Second lagest value is : " + secondLargest);
        }
    }
}
