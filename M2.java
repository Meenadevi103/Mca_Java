class C2{
	public int add(int a,int b){
		int sum=a+b;
		return sum;
		}
	public String add(String a,String b){
		return a+b;
}}
class M2{
	public static void main(String args[]){
	C2 obj;
	obj= new C2();
	System.out.println(obj.add(10,2));
	System.out.println(obj.add("ann","lio"));

	

}
}