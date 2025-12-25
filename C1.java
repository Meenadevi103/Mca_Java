import java.io.*;
import java.util.Scanner;
class C1{
public static void main(String args[]){
int sum=0,i=1;
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
while(i<=n){
sum=sum+i;
i++;}
System.out.println(sum);
}
}