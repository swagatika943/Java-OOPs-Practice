package Part2.Polymorphism.Problem11;

public class Cow extends Animal{
    public Cow(String name){
        super(name);
    }
    @Override
    public void makeSound(){
        System.out.println("Cow moos");
    }
}
