import java.io.*;
import java.util.*;

class Array4 {
    public static void main(String args[]) {
        int a[][], r, c, i, j;
        Scanner s = new Scanner(System.in);

        System.out.println("Enter the number of rows and columns:");
        r = s.nextInt();
        c = s.nextInt();
        a = new int[r][c];
        for (i = 0; i < r; i++) {
             a[i] = new int[c+i];
            }
        
        System.out.println("\nThe matrix1 is:");
        for (i = 0; i < r; i++) {
            for (j = 0; j < c+i; j++) {
                System.out.println("Enter a["+i+"]["+j+"]");
	    a[i][j]=s.nextInt();
        }
	}
        for (i = 0; i < r; i++) {
            for (j = 0; j < c+i; j++) {
                System.out.print(a[i][j]+"\t");
            }
        System.out.println();
	
}}
    }

