package Part2.Polymorphism.Problem10;

public class Developer extends Employee{
    String programmingLanguage;
    public Developer(String name, double sal, String programmingLanguage){
        super(name, sal);
        this.programmingLanguage=programmingLanguage;
    }
    public void writeCode() {
        System.out.println("Developer is writing code using " + programmingLanguage);
    }
}
