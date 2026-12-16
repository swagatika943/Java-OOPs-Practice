package Part2.Abstract.Problem6;

class Developer extends Employee{
    double projectBonus;
    public Developer(String name, int empId, double basicSal, double projectBonus){
        super(name, empId, basicSal);
        this.projectBonus=projectBonus;
    }
    @Override
    double calculateSal(){
        return  basicSal+projectBonus;
    }
    @Override
    void performTask(){
        System.out.println("Developer is writing code");
    }
}
