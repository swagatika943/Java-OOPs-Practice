package Part2.Abstract.Problem8;

class Doctor extends HospitalStaff{
    double consultationFee;
    int patientsAttended;
    public Doctor(String staffName, int staffId, double basicSal,double consultationFee, int patientsAttended){
        super(staffName,staffId,basicSal);
        this.consultationFee=consultationFee;
        this.patientsAttended=patientsAttended;
    }
    @Override
    double calculateSalary(){
        return basicSal+ (consultationFee*patientsAttended);
    }
    @Override
    void performDuty(){
        System.out.println("Doctor is treating patients");
    }
}
