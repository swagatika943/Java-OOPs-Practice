package Part2.Polymorphism.Problem11;

public class Main {
    public static void main(String[]args){
        Animal a;
        a= new Dog("Snow");
        a.displayName();
        a.makeSound();
        System.out.println();
        a= new Cat("Cloe");
        a.displayName();
        a.makeSound();
        System.out.println();
        a= new Cow("Bella");
        a.displayName();
        a.makeSound();
    }
}
