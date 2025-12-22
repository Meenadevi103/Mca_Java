import java.util.*;

class SearchThread extends Thread{
    int start,end,key;
    int arr[]=new int[10];
    SearchThread(int arr[],int start, int end, int key){
    this.start=start;
    this.end=end;
    this.arr=arr;
    this.key=key;
    }
    public void run(){
    for(int i=start;i<end;i++){
        if(key==arr[i]){
            System.out.println("Found"+" "+i+" "+"by"+Thread.currentThread().getName());
        }
        }
    }
}

class ThreadSearch {
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int arr[]=new int[10];
    System.out.println("enter the size of the array:");
    int n=sc.nextInt();
    System.out.println("enter array elemnts");
    for(int i=0;i<n;i++){
        System.out.println("enter array elemnts"+" "+i);
        arr[i]=sc.nextInt();
    }
    System.out.println("enter element to search:");
    int key=sc.nextInt();
    int numthread=n/5;
    int start=0;
    int end;
    for(int j=0;j<numthread;j++){
        end=start+5;
        SearchThread t=new SearchThread(arr,start,end,key);
        t.setName("thread-"+ (j+1));
        t.start();
        start=end;
    }

    }
    
}