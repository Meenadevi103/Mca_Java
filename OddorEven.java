import java.util.*;
class Check{
	public void even(int num){
	if(num%2==0){
	System.out.println("even");
	}	
	else{
	System.out.println("odd");
}
}
	}
class OddorEven{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	System.out.println("enter a number:");
	int num=sc.nextInt();
	Check c=new Check();	
	c.even(num);
}
}
