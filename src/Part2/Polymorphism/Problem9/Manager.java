package Part2.Polymorphism.Problem9;

public class Manager extends Employee{
    int teamSize;
    public Manager(String name, double sal, int teamSize){
        super(name, sal);
        this.teamSize=teamSize;
    }
    @Override
    public void displayRole(){
        System.out.println("Role: Manager");
    }
}
