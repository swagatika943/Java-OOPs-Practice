package Part2.Abstract.Problem9;

abstract class Leave {
    String empName;
    int empId;
    int availableLeaves;
    public Leave(String empName, int empId, int availableLeaves){
        this.empName=empName;
        this.empId=empId;
        this.availableLeaves=availableLeaves;
    }
    abstract int calculateRemainingLeaves(int requestedLeaves);
    abstract void displayLeaveType();
    void displayDetails(){
        System.out.println("EmployeeName: "+empName);
        System.out.println("EmpId: "+empId);
        System.out.println("AvailableLeaves: "+availableLeaves);
    }
}
