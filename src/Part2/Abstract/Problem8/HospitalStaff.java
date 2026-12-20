package Part2.Abstract.Problem8;

abstract class HospitalStaff {
    String staffName;
    int staffId;
    double basicSal;
    public HospitalStaff(String staffName, int staffId, double basicSal){
        this.staffName=staffName;
        this.staffId=staffId;
        this.basicSal=basicSal;
    }
    abstract double calculateSalary();
    abstract void performDuty();
    void displayDetails(){
        System.out.println("StaffName:"+staffName);
        System.out.println("StaffId:"+staffId);
        System.out.println("BasicSal:"+basicSal);
    }
}
