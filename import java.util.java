import java.util.Scanner;
class Complex{
    double real,img;
    void read(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter real part");
        real=sc.nextDouble();
        System.out.println("Enter real part");
        img=sc.nextDouble();
    }
    void display(){
        System.out.println(real + "+"+ img+"i");
    }
    Complex add(Complex c){
        Complex temp=new Complex();
        temp.real=real+c.real;
        temp.img=img+c.img;
        return temp;
    }
    Complex multiply(Complex c){
        Complex temp=new Complex();
        temp.real=real+c.real;
        temp.img=img+c.img;
        return temp;
    }
}
public class Main{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        Complex c-new Complex()


        ++++
    }
}

