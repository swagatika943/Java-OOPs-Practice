package Part2.Polymorphism.Problem10;

public class Employee {
    String name;
    double sal;
    public Employee(String name, double sal){
        this.name=name;
        this.sal=sal;
    }
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + sal);
    }
}
