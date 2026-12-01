package Part2.Polymorphism.Problem8;

public class Tester extends Employee{
    String testingTool;
    public Tester(String name, double sal, String testingTool){
        super(name, sal);
        this.testingTool=testingTool;
    }
    @Override
    public double calculateBonus(){
        return sal * 0.08;
    }
}
