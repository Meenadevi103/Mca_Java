import java.io.*;
import java.util.*;

class Array3 {
    public static void main(String args[]) {
        int a[][], r, c, i, j,b[][],sum[][],r1,c1;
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
        r1 = s.nextInt();
        c1 = s.nextInt();
        b = new int[r][c];


        for (i = 0; i < r1; i++) {
            for (j = 0; j < c1; j++) {
                System.out.println("Enter b[" + i + "][" + j + "]: ");
                b[i][j] = s.nextInt();
            }
        }


        System.out.println("\nThe matrix is:");
        for (i = 0; i < r1; i++) {
            for (j = 0; j < c1; j++) {
                System.out.print(b[i][j] + "\t");
            }
            System.out.println();

        }
	sum=new int[r][c];
	  for (i = 0; i < r; i++) {
            for (j = 0; j < c1; j++) {
		sum[i][j]=a[i][j]+b[i][j];
		}}
       System.out.println("\nThe matrix is:");

	  for (i = 0; i < r; i++) {
            for (j = 0; j < c1; j++) {
		 System.out.print(sum[i][j] + "\t");
		}
	    System.out.println();

	
}

	
    }
}
