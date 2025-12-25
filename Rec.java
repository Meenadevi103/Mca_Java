import java.util.Scanner;
class Rec{
    public static void desc(int n){
        if(n==0){
            return;
        }
        System.out.println(n+" ");
        desc(n-1);
    }
    public static void neg(int n){
        if(n<-n){
            return;
        }
        System.out.println(n+" ");
        neg(n-1);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
       int num=sc.nextInt();
       System.out.println("1-n:");
       neg(1);
        System.out.println("n-1:");
       desc(num);
    }
}