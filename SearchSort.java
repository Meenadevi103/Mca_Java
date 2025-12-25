import java.io.*;
import java.util.Scanner;
class SearchSort{
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter size of an array:");
    int num=sc.nextInt();
    int key;
    boolean found=false;
    int arr[]=new int[num];

    for(int i=0;i<num;i++){
        System.out.println("enter elements"+" "+i +" "+"of an array:");
        arr[i]=sc.nextInt();
    }
    System.out.println(" Enter the elemnt to search:");
    key=sc.nextInt();
    for(int i=0;i<num;i++){
        if(key==arr[i]){
            System.out.println(+arr[i]+" "+" Found"+" "+"in the position"+" "+i);
            found=true; 
            break;
        }}
    if(!found){
            System.out.println(" Not Found");
        }
    
    
    System.out.println(" array:");
    for(int i=0;i<num;i++){
        System.out.print(arr[i]+" ");
    }
    
    for(int i=0;i<num-1;i++){
        for(int j=i+1;j<num;j++){
        if(arr[i]>arr[j]){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        }}
    }
    System.out.println("\nSorted Array:");
        for(int i = 0; i < num; i++) {
            System.out.print(arr[i] + " ");
        }
}
}