public class p15 {
    public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
        int arr[] = new int[n];
        int smallest = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
	System.out.println("Enter size of array:");
	int n=sc.nextInt();
	System.out.println("enter array");
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
	}
	int smallest = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

	for (int i = 0; i < n; i++) {
	 if (arr[i] < smallest) {
	 second = smallest; 
	 smallest = arr[i]; } 
	else if (arr[i] < second && arr[i] != smallest) {
	 second = arr[i]; } }
	 System.out.println("Second smallest = " + second); } }
