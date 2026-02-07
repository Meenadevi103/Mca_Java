class Animal{
    public void ani(){
        System.out.println("An Animal is there");
    }
}
class Dog extends Animal{
    public void show(){
        System.out.println("Oh it was a Dog!!");
    }
}
class Engine{
    public void start(){
        System.out.println("Starting.........");
    }
}
class Car{
    Engine e=new Engine();
    
    public void go(){
        e.start();
        System.out.println("CAR Started");
    }
}
class Relationship{
    public static void main(String[] args) {
    Dog d=new Dog();
    Car c=new Car();
    c.go();
    d.ani();
    d.show();
    }

}