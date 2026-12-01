package Part2.Polymorphism.Problem8;

public class Developer extends Employee{
    String programmingLag;
    public Developer(String name, double sal, String programmingLag){
        super(name, sal);
        this.programmingLag=programmingLag;
    }
    @Override
    public double calculateBonus(){
        return sal * 0.10;
    }
}
