import java.io.*;
import java.util.*;

class Array3 {
    public static void main(String args[]) {
        int a[][], r, c, i, j,b[i][j],sum;
        Scanner s = new Scanner(System.in);

        System.out.println("Enter the number of rows and columns:");
        r = s.nextInt();
        c = s.nextInt();

        a = new int[r][c];


        for (i = 0; i < r; i++) {
            for (j = 0; j < c; j++) {
                System.out.println("Enter a[" + i + "][" + j + "]: ");
                a[i][j] = s.nextInt();
            }
        }


        System.out.println("\nThe matrix1 is:");
        for (i = 0; i < r; i++) {
            for (j = 0; j < c; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();

        }
        System.out.println("Enter the number of matrix2 rows and columns:");
        r = s.nextInt();
        c = s.nextInt();

        a = new int[r][c];


        for (i = 0; i < r; i++) {
            for (j = 0; j < c; j++) {
                System.out.println("Enter b[" + i + "][" + j + "]: ");
                b[i][j] = s.nextInt();
            }
        }


        System.out.println("\nThe matrix is:");
        for (i = 0; i < r; i++) {
            for (j = 0; j < c; j++) {
                System.out.print(b[i][j] + "\t");
            }
            System.out.println();

        }
	  for (i = 0; i < r; i++) {
            for (j = 0; j < c; j++) {
		sum[i][j]=a[i][j]+b[i][j];
		}}
	  for (i = 0; i < r; i++) {
            for (j = 0; j < c; j++) {
		 System.out.print(sum[i][j] + "\t")
		}}

	
    }
}
