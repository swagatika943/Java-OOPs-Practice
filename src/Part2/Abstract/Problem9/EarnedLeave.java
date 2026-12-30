package Part2.Abstract.Problem9;

class EarnedLeave extends Leave{
    int requestedLeaves;
    public EarnedLeave(String empName, int empId, int availableLeaves, int requestedLeaves){
        super(empName, empId, availableLeaves);
        this.requestedLeaves=requestedLeaves;
    }
    @Override
    int calculateRemainingLeaves(int requestedLeaves) {
        if (requestedLeaves <= availableLeaves) {
            return availableLeaves - requestedLeaves;
        } else {
            System.out.println("Insufficient earned leaves");
            return availableLeaves;
        }
    }
    @Override
    void displayLeaveType(){
        System.out.println("Leave Type: Earned Leave");
    }
}
