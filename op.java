class op {
    public static void main(String[] args) {

        // Check for required number of arguments
        if (args.length < 3) {
            System.out.println("Usage: java CLA2 <num1> <num2> <operation>");
            System.out.println("Operations:");
            System.out.println("0 = Addition");
            System.out.println("1 = Subtraction");
            System.out.println("2 = Multiplication");
            System.out.println("3 = Division");
            System.out.println("4 = Remainder");
            return;
        }

        int n1 = Integer.parseInt(args[0]);
        int n2 = Integer.parseInt(args[1]);
        int op = Integer.parseInt(args[2]);

        switch (op) {
            case 0:
                System.out.println("Result (Addition): " + (n1 + n2));
                break;

            case 1:
                System.out.println("Result (Subtraction): " + (n1 - n2));
                break;

            case 2:
                System.out.println("Result (Multiplication): " + (n1 * n2));
                break;

            case 3:
                if (n2 == 0) {
                    System.out.println("Cannot divide by zero.");
                } else {
                    System.out.println("Result (Division): " + ((double)n1 / n2));
                }
                break;

            case 4:
                if (n2 == 0) {
                    System.out.println("Cannot find remainder with zero.");
                } else {
                    System.out.println("Result (Remainder): " + (n1 % n2));
                }
                break;

            default:
                System.out.println("Invalid operation!");
                System.out.println("Use: 0=Add, 1=Subtract, 2=Multiply, 3=Divide, 4=Remainder");
        }
    }
}
