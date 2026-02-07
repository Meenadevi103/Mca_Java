import java.util.Scanner;
//===============A================================
class A{
    int a;
    public A(){
        a=0;
    }
    public A(int number){
        a=number;
    }
    public void read(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter  a number:");
        a=sc.nextInt();
    }
    public void disp(){
        System.out.println(a);
    }
}
//=====================B======================
class B extends A{
    String name;
    public B(){
        name="names";
    }
    public B(String names,int num){
        super(num);
        name=names;
    }
    public void read(){
        super.read();
        Scanner sc=new Scanner(System.in);
        sc.nextLine();
        System.out.println("enter  a name:");
        name=sc.nextLine();
    }
    public void disp(){
        System.out.println(name);
        super.disp();
}
}
//==============================C================
class C extends B{
    float num;
    public C(){
        num=100;
    }
    public C(float no,String name,int number){
       super(name,number);
       num=no;
    }
    public void read(){
        super.read();
        Scanner sc=new Scanner(System.in);
        System.out.println("enter  a floating number:");
        num=sc.nextFloat();
    }
    public void disp(){
        System.out.println(num);
        super.disp();
}
}
class Mul{
public static void main(String args[]){
    Scanner s=new Scanner(System.in);
    int ch;
    while(true){
    System.out.println("\nSelect the Object to Create:");
    System.out.println("1. Class A");
    System.out.println("2. Class B");
    System.out.println("3. Class C");
    System.out.println("4. Exit");
    System.out.print("Enter choice: ");    
    ch=s.nextInt();
        switch (ch){
            case 1:
                A obj1=new A();
                obj1.read();
                obj1.disp();
                break;
            case 2:
                B obj2=new B();
                obj2.read();
                obj2.disp();
                break;
            case 3:
                C obj3=new C();
                obj3.read();
                obj3.disp();
                break;
            case 4:
                System.out.println("Exiting...");
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }
}
}