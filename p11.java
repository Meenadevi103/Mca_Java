import java.util.Scanner;

class p11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int i = 1;
        int sum = 0;
        int groupSum = 0;   // for 1+2+3+...+i
        while (i <= n) {
            groupSum = groupSum + i;  // add i to group
            sum = sum + groupSum;     // add group to total
            i++;
        }

        System.out.println("Total Sum = " + sum);
    }
}
