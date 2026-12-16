package Part2.Abstract.Problem6;

class Tester extends Employee {
    double overtimePay;
    public Tester(String name, int empId, double basicSal, double overtimePay){
        super(name, empId, basicSal);
        this.overtimePay=overtimePay;
    }
    @Override
    double calculateSal(){
        return basicSal+overtimePay;
    }
    @Override
    void performTask(){
        System.out.println("Tester is testing the application");
    }
}
