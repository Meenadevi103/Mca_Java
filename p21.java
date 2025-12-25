import java.util.*;

public class p21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a, b and c:");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double d = b * b - 4 * a * c;  // discriminant

        if (d > 0) {
            double r1 = (-b + Math.sqrt(d)) / (2 * a);
            double r2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.println("Two real roots:");
            System.out.println(r1);
            System.out.println(r2);
        } 
        else if (d == 0) {
            double r = -b / (2 * a);
            System.out.println("One real root:");
            System.out.println(r);
        } 
        else {
            System.out.println("Imaginary roots.");
        }
    }
}
