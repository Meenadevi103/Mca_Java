class Parent{
    public void showMessage(){
        System.out.println("Parent says: Hello,I Like apple");
    }

}
class Child extends Parent{
    public void showMessage(){
        System.out.println("Child says: Hello,I Like chocolates");
        super.showMessage();
    }
}
class FunOver2{
    public static void main(String args[]){
        Child c=new Child();
        c.showMessage();

    }
}
