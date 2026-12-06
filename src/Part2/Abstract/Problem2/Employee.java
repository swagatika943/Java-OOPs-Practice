package Part2.Abstract.Problem2;

abstract class Employee {
    String name;
    int empId;
    double basicSal;
    public Employee(String name, int empId, double basicSal){
        this.name=name;
        this.empId=empId;
        this.basicSal=basicSal;
    }
    abstract double calculateSal();
    void displayDetails(){
        System.out.println("Name:"+name);
        System.out.println("EmpId:"+empId);
        System.out.println("BasicSal:"+basicSal);
    }
}
