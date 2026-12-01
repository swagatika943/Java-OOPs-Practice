package Part2.Polymorphism.Problem8;

public class Manager extends  Employee{
    int teamSize;
    public Manager(String name, double sal, int teamSize){
        super(name, sal);
        this.teamSize=teamSize;
    }
    @Override
    public double calculateBonus(){
        return sal * 0.20;
    }
}
