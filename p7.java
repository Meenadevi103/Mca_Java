import java.util.*;

class p7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 3 numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        // SINGLE STATEMENT to find minimum
        int min = (a<b)?((a<c)?a:c):((b<c)?b:c);
        System.out.println("Minimum = " + min);
    }
}
