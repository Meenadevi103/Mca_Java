import java.util.Scanner;

public class p13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int secret = 27;
        int guess;
        int count = 0;

        do {
            System.out.print("Enter a number between 20 and 30: ");
            guess = sc.nextInt();
            count++;
        } while (guess != secret);

        System.out.println("Correct! Attempts: " + count);
    }
}
