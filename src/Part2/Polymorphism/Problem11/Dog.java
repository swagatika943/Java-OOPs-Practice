package Part2.Polymorphism.Problem11;

public class Dog extends Animal{
    public Dog(String name){
        super(name);
    }
    @Override
    public void makeSound(){
        System.out.println("Dog barks");
    }
}
