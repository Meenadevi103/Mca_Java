import java.util.*;

class Parent{
 Parent(String pname){

        System.out.println("parent constructor is called"+" " +pname);
    
 }   
}
class child extends Parent{
    child(String pname,String cname){
        super(pname);
       
        System.out.println("child constructor is called" +" "+cname); 
        
    }
}
public class PassArg{
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);            
    System.out.print("Enter parent name: ");
    String pname = sc.nextLine();
        
    System.out.print("Enter child name: ");
    String cname = sc.nextLine();
    child c=new child(pname,cname);
    
    }   
}