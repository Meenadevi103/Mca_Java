import java.util.*;
class gcd{
	public int val(int u,int v){
	if(u==0)
		return v;
	return val(v%u,u);
}
	public int lcm(int u,int v){
		return (u*v)/val(u,v);
	}
	}

class Lcm_Gcd{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	System.out.println("enter a number:");
	int num=sc.nextInt();
	System.out.println("enter a number:");
	int num1=sc.nextInt();
	gcd c=new gcd();	
	int res=c.lcm(num,num1);
 	System.out.println("LCM is: " + res);
    
}
}