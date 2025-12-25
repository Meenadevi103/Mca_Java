import java.io.*;
class p4{
public static void main(String[] args){
int a =Integer.parseInt(args[0]);
int b =Integer.parseInt(args[1]);
System.out.println("a="+a+ " "+"b=" +b);
int temp=a;
a=b;
b=temp;
System.out.println("a="+a+ " "+"b=" +b);
}
}