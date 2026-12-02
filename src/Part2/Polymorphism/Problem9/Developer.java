package Part2.Polymorphism.Problem9;

public class Developer extends Employee{
    String programmingLanguage;
    public Developer(String name, double sal, String programmingLanguage){
        super(name, sal);
        this.programmingLanguage=programmingLanguage;
    }
    @Override
    public void displayRole(){
        System.out.println("Role: Developer");
    }
}
