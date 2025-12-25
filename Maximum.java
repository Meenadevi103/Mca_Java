import java.io.*;
import java.util.Scanner;
class Maximum{
    public static int maxnum(int a,int b){
        if(a>b)
            return a;
        else
            return b;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 3 numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int temp=maxnum(a,b);
        int maxTemp=maxnum(temp,c);
        System.out.println("the max of "+a+" "+b+" "+c+" "+"is :"+maxTemp);
    }
}
















