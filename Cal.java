import java.util.Scanner;
class calc{
    int a,b;
    public calc(int x,int y){
        a=x;
        b=y;
    }
    public int add(){
        return a+b;
    }
    public int sub(){
        return a-b;
    }
    public int div(){
        return a/b;
    }
    public int mul(){
        return a*b;
    }
}
class Cal{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("\nSelect an Operation:");
            System.out.println("1. ADD");
            System.out.println("2. SUB");
            System.out.println("3. DIV");
            System.out.println("4. MUL");
            System.out.println("5. EXIT");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();          
            System.out.println("Enter 2 numbers:");
            int x=sc.nextInt();
            int y=sc.nextInt();
            calc obj=new calc(x,y);
            switch(ch){
                case 1:
                    System.out.println("Result="+obj.add());
                    break;
                case 2:
                    System.out.println("Result = " + obj.sub());
                    break;
                case 3:
                    System.out.println("Result = " + obj.div());
                    break;
                case 4:
                    System.out.println("Result = " + obj.mul());
                     break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}