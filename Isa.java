class Animal{
    public void eat(){
        System.out.println("Animal is eating");
    }
}
class Dog extends Animal{
    public void bark(){
        System.out.println("Dog is barking");
    }
}
class Engine{
    public void start(){
        System.err.println("Starting.........");
    }
}
class Car{
    Engine e=new Engine();
    
    public void go(){
        e.start();
        System.out.println("runninggg");
    }
}
class Relationship{
    public static void main(String[] args) {
    Dog d=new Dog();
    Car c=new Car();
    c.go();
    d.eat();
    d.bark();
    }

}