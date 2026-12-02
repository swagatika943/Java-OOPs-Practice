package Part2.Polymorphism.Problem9;

public class Employee {
    String name;
    double sal;
    public Employee(String name, double sal){
        this.name=name;
        this.sal=sal;
    }
    public double calculateBonus(double percentage){
        return sal * percentage/100;
    }
    public double calculateBonus(double percentage, double extraBonus){
        return (sal * percentage/100) + extraBonus;
    }
    public void displayRole(){
        System.out.println("Role: Employee");
    }
    public void displayEmpDetails(){
        System.out.println("Name:"+ name);
        System.out.println("Sal:"+sal);
    }
}
