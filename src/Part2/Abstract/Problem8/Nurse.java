package Part2.Abstract.Problem8;

class Nurse extends HospitalStaff{
    double nightShiftAllowance;
    public Nurse(String staffName, int staffId, double basicSal, double nightShiftAllowance){
        super(staffName,staffId,basicSal);
        this.nightShiftAllowance=nightShiftAllowance;
    }
    @Override
    double calculateSalary(){
        return basicSal+ nightShiftAllowance;
    }
    @Override
    void performDuty(){
        System.out.println("Nurse is taking care of patients");
    }
}
