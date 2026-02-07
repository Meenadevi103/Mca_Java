import java.io.*;
class C1{
	public void disp(){
		System.out.println("in sisp");
}
	public void show(){
		disp();
		System.out.println("in show");
		disp();
}}
class M1{
	public static void main(String args[]){
	C1 obj;
	obj= new C1();
	System.out.println("in MAIN");
	obj.disp();
	System.out.println("back to main");
	obj.show();
	System.out.println("finish");
	

}
}