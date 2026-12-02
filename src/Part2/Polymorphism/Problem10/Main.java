package Part2.Polymorphism.Problem10;

public class Main {
    public static void main(String[]args){
        Developer d = new Developer("Swagatika", 70000, "Java");
        //UpCasting
        Employee e = d;   //the child object is assigned to a parent reference
        e.displayDetails();
        //DownCasting
        Developer dev = (Developer) e;   //convert the parent reference back into a Developer reference, allowing access to the child-specific method
        dev.writeCode();
        if(e instanceof Developer){  // instanceof: It checks whether the actual object is an instance of Developer
            System.out.println("This is a Developer object");
        }
    }
}
