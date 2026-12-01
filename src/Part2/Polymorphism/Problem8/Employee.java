package Part2.Polymorphism.Problem8;

public class Employee {
    String name;
    double sal;
    public Employee(String name, double sal){
        this.name=name;
        this.sal=sal;
    }
    public double calculateBonus(){
        return sal * 0.05;
    }
    public void displayDetails(){
        System.out.println("Name:"+ name);
        System.out.println("Sal:"+sal);
    }
}
