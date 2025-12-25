import java.util.Scanner;

class Matrix {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        // ======== MATRIX A INPUT ========
        System.out.println("Enter rows of Matrix A:");
        int r1 = sc.nextInt();
        System.out.println("Enter columns of Matrix A:");
        int c1 = sc.nextInt();

        int A[][] = new int[r1][c1];

        System.out.println("Enter elements of Matrix A:");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                A[i][j] = sc.nextInt();
            }
        }

        // PRINT MATRIX A
        System.out.println("\nMatrix A:");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }

        // ======== MATRIX B INPUT ========
        System.out.println("\nEnter rows of Matrix B:");
        int r2 = sc.nextInt();
        System.out.println("Enter columns of Matrix B:");
        int c2 = sc.nextInt();

        int B[][] = new int[r2][c2];

        System.out.println("Enter elements of Matrix B:");
        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++){
                B[i][j] = sc.nextInt();
            }
        }

        // PRINT MATRIX B
        System.out.println("\nMatrix B:");
        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++){
                System.out.print(B[i][j] + " ");
            }
            System.out.println();
        }

        // ======== MATRIX ADDITION ========
        System.out.println("\n--- MATRIX ADDITION ---");
        if(r1 == r2 && c1 == c2){
            int C[][] = new int[r1][c1];

            for(int i=0;i<r1;i++){
                for(int j=0;j<c1;j++){
                    C[i][j] = A[i][j] + B[i][j];
                }
            }

            System.out.println("A + B:");
            for(int i=0;i<r1;i++){
                for(int j=0;j<c1;j++){
                    System.out.print(C[i][j] + " ");
                }
                System.out.println();
            }

        } else {
            System.out.println("Addition NOT possible. (Matrix sizes must be same)");
        }

        // ======== MATRIX MULTIPLICATION ========
        System.out.println("\n--- MATRIX MULTIPLICATION ---");
        if(c1 == r2){
            int M[][] = new int[r1][c2];
            // MULTIPLICATION LOGIC
            for(int i=0;i<r1;i++){
                for(int j=0;j<c2;j++){
                    M[i][j] = 0;
                    for(int k=0;k<c1;k++){
                        M[i][j] += A[i][k] * B[k][j];
                    }
                }
            }
            System.out.println("A × B:");
            for(int i=0;i<r1;i++){
                for(int j=0;j<c2;j++){
                    System.out.print(M[i][j] + " ");
                }
                System.out.println();
            }
        } else {
            System.out.println("Multiplication NOT possible. (c1 must equal r2)");
        }
    }
}
