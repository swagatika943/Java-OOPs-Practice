package Part2.Polymorphism.Problem10;

public class Manager extends Employee{
    int teamSize;
    public Manager(String name, double sal, int teamSize){
        super(name, sal);
        this.teamSize=teamSize;
    }
    public void manageTeam() {
        System.out.println("Manager is managing " + teamSize + " employees");
    }
}
