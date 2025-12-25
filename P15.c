public class P15 {
    public static void main(String[] args) {
        int arr[] = new int[n];
        int smallest = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
	System.out.println("enter array");
  	Scanner sc = new Scanner(System.in);

        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        for (int x : arr) {
            if (x < smallest) {
                second = smallest;
                smallest = x;
            } else if (x < second && x != smallest) {
                second = x;
            }
        }
        System.out.println("Second smallest = " + second);
    }
}
