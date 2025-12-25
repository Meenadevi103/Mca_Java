class p5 {
    public static void main(String[] args) {

        int a = 5;   // 0101
        int b = 3;   // 0011

        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // Bitwise Logical Operators
        System.out.println("\nBITWISE OPERATORS:");
        System.out.println("a & b  = " + (a & b));
        System.out.println("a | b  = " + (a | b));
        System.out.println("a ^ b  = " + (a ^ b));
        System.out.println("~a     = " + (~a));

        // Shift Operators
        System.out.println("\nSHIFT OPERATORS:");
        System.out.println("a << 1  = " + (a << 1));
        System.out.println("a >> 1  = " + (a >> 1));
    }
}
