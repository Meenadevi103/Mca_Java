import java.io.*;
class Array{
    int a[],n;
    public void readSize() throws IOException,NumberFormatException{
        DataInputStream din;
        din = new DataInputStream(System.in);
        System.out.println("enter n");
        String s=din.readLine();
        int n=Integer.parseInt(s);
    }
    public void readArrayElements() throws IOException,NumberFormatException,ArrayIndexOutOfBoundsException{
        DataInputStream din;
        din = new DataInputStream(System.in);
        readSize();
        a=new  int[n];
        for(int i=0;i<n;i++){
            System.out.println("eneter a["+ i +"]");
            // a[i]=Integer.parseInt();
            String s=din.readLine();
            a[i] = Integer.parseInt(s);
        }
    }
    public void dispArray() throws ArrayIndexOutOfBoundsException{
            int i;
            for(i=0;i<n;i++){
                System.out.println(a[i]);
            }
        }
    }

class ThrowsExc{
    public static void main(String args[]){
    // try{
    //     Array obj=new Array();
    //     obj.readArrayElements();
    //     obj.dispArray();
    // }
    // catch(IOException e1){
    //     System.out.println("Error IO"+e1);
    // }
    // catch(NumberFormatException e2){
    //     System.out.println("Error NumberFormatException"+e2);
    // }
    // catch(ArrayIndexOutOfBoundsException e3){
    //     System.out.println("Error ArrayIndexOutofBoundsException"+e3);
    // }
    // catch(Exception e4){
    //     System.out.println("Error"+e4);
    // }
    }
}