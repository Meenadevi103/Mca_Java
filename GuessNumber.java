import java.io.*;
import java.util.Scanner;
class GuessNumber{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int sec=25;
	int count=0;
	int num;
	do{
	System.out.println("Enter a number between 20-30:");
	num=sc.nextInt();
	count++;
	if(num>secret){
	System.out.println("Too Low!!  Enter a number between 20-30:");
	}
	else if(num>secret){
	System.out.println("Too high!!  Enter a number between 20-30:");
	}
	}while(num!=sec);
	System.out.println("You Guessed Correct Nmmber");
	System.out.println("Total Attempts="  +count);

	
}
}