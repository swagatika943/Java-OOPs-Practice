package Part2.Abstract.Problem9;

class CasualLeave extends Leave {
    int requestedLeaves;
    public CasualLeave(String empName, int empId, int availableLeaves, int requestedLeaves){
        super(empName, empId, availableLeaves);
        this.requestedLeaves=requestedLeaves;
    }
    @Override
    int calculateRemainingLeaves(int requestedLeaves){
        if(requestedLeaves <= availableLeaves){
            return availableLeaves - requestedLeaves;
        } else {
            System.out.println("Insufficient casual leaves");
            return availableLeaves;
        }
    }
    @Override
    void displayLeaveType(){
        System.out.println("Leave Type: Casual Leave");
    }
}
