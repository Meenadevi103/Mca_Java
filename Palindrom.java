import java.util.Scanner;
class Palindrom{
public static int reverse(int n){
    int reverse=0;
    while(n>0){
    int digit=n%10;
    reverse=reverse*10+digit;
    n=n/10;}
    return reverse;
}
public static boolean palindrome(int n){
    int palin=reverse(n);
    return n==palin;
    
}
public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    if (palindrome(num)){
    System.out.println(num+"is palindrome");
    }
    else{
    System.out.println(num+"is not palindrome");
    }
}
}