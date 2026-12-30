package Part2.Abstract.Problem9;

class SickLeave extends Leave{
    int requestedLeaves;
    public SickLeave(String empName, int empId, int availableLeaves, int requestedLeaves){
        super(empName, empId, availableLeaves);
        this.requestedLeaves=requestedLeaves;
    }
    @Override
    int calculateRemainingLeaves(int requestedLeaves) {
        if (requestedLeaves <= availableLeaves) {
            return availableLeaves - requestedLeaves;
        } else {
            System.out.println("Insufficient sick leaves");
            return availableLeaves;
        }
    }
    @Override
    void displayLeaveType(){
        System.out.println("Leave Type: Sick Leave");
    }
}
