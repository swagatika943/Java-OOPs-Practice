package Part2.Abstract.Problem2;

class Developer extends Employee{
    double bonus;
    public Developer(String name, int empId, double basicSal, double bonus){
        super(name, empId, basicSal);
        this.bonus=bonus;
    }
    @Override
    double calculateSal() {
        return basicSal + bonus;
    }
}
