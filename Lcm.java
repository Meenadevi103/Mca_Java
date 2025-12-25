import java.util.*;
class Check{
	public void even(int num,int num1){
	int sum=0;
	int max=Math.max(num,num1);
	
	while(true){
	
	if(max%num==0 && max%num1==0){
	break;
	}
	max++;
	}
	System.out.println(max);	

}
	}
class Lcm{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	System.out.println("enter a number:");
	int num=sc.nextInt();
	System.out.println("enter a number:");
	int num1=sc.nextInt();
	Check c=new Check();	
	c.even(num,num1);
}
}