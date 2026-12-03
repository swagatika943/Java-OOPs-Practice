package Part2.Polymorphism.Problem11;

public class Animal {
    String name;
    public  Animal(String name){
        this.name=name;
    }
    public void makeSound(){
        System.out.println("Animal makes a sound");
    }
    public void displayName(){
        System.out.println("Animal Name:"+name);
    }
}
