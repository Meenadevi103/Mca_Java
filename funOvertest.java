import java.util.Scanner;
class author{
    String aname;
    int anumber;
    public void read(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the name of the Author:");
        aname=sc.nextLine();
        System.out.println("enter the anumber of Author:");
        anumber=sc.nextInt();
    }
    public void disp(){
        System.out.println("The name of author:"+aname);
        System.out.println("The numbr of author:"+anumber);
    }
    public author() {
        aname="CHARLES";
        anumber=150;
    }
    public author(String name,int number) {
        aname=name;
        anumber=number;
    }
}
class book extends author{
    String bname;
    float bprice;
    public book() {
        bname="wings";
        bprice=190;
    }
    public book(String name,float price,String aname,int anumber){
        super(aname,anumber);// //first check statements chck values for base classonly after excuting base class constructor 
        bname=name;
        bprice=price;
        
    }
    public void read(){
        
        Scanner s=new Scanner(System.in);
        System.out.println("enter the name of book:");
        bname=s.nextLine();
        System.out.println("enter the price:");
        bprice=s.nextInt();
        super.read();
    }
    public void disp(){
        
        System.out.println("The name of book:"+bname);
        System.out.println("The price of book:"+bprice);
        super.disp();
    }

}
class funOvertest{
    public static void main(String args[]){
        book b=new book();
        book b1=new book("truth",120,"lina",890);
        b1.disp();
        // b.read();
        b.disp();
    }
}