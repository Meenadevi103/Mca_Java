class p6 {
    public static void main(String[] args) {

        int a = Integer.parseInt(args[0]);   // 0101
        int b = Integer.parseInt(args[1]); 
	int c = Integer.parseInt(args[2]);   // 0011
	if(a<b){
		System.out.println("b is greater"+b);}
	else if(a<c){
		System.out.println("c is greater"+c);}
	else{
		System.out.println("a is greater"+a);}
    }
}
