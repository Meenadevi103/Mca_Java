import java.util.*;

public class p18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a[][] = new int[2][3];

        System.out.println("Enter 2x3 matrix:");
        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 3; j++)
                a[i][j] = sc.nextInt();

        int sum1 = a[0][0] + a[0][1] + a[0][2];
        int sum2 = a[1][0] + a[1][1] + a[1][2];

        int col1 = a[0][0] + a[1][0];
        int col2 = a[0][1] + a[1][1];
        int col3 = a[0][2] + a[1][2];

        System.out.println(a[0][0] + " " + a[0][1] + " " + a[0][2] + " | " + sum1);
        System.out.println(a[1][0] + " " + a[1][1] + " " + a[1][2] + " | " + sum2);
        System.out.println("---------");
        System.out.println(col1 + " " + col2 + " " + col3);
    }
}
