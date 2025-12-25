import java.util.Scanner;

public class p8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int a = sc.nextInt();
        System.out.println("Enter second number: ");
        int b = sc.nextInt();
        int diff = 0;
        // If a > b, count down from a to b
        if (a > b) {
            while (a != b) {
                a--;      // move a towards b
                diff++;   // count steps
            }
        } 
        // If b > a, count down from b to a
        else {
            while (b != a) {
                b--;      // move b towards a
                diff++;   // count steps
            }
        }

        System.out.println("Difference = " + diff);
    }
}
