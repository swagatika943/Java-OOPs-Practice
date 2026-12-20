package Part2.Abstract.Problem8;

class Receptionist extends HospitalStaff{
    double performanceBonus;
    public Receptionist(String staffName, int staffId, double basicSal, double performanceBonus){
        super(staffName,staffId,basicSal);
        this.performanceBonus=performanceBonus;
    }
    @Override
    double calculateSalary(){
        return basicSal+ performanceBonus;
    }
    @Override
    void performDuty(){
        System.out.println("Receptionist is managing patient appointments");
    }
}
