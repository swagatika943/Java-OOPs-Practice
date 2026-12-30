package Part2.Abstract.Problem9;

public class Main {
    public static void main(String[]args){
        Leave[] l = new Leave[3];
        l[0] = new CasualLeave("Swagatika", 101, 12, 3);
        l[1] = new SickLeave("Ammu", 102, 10, 4);
        l[2] = new EarnedLeave("Luncy", 103, 15, 5);
        System.out.println("----- Employee Leave Management System------");
        for(int i=0; i<l.length; i++){
            l[i].displayDetails();
            l[i].displayLeaveType();

            if(i==0){
                System.out.println("Remaining Leaves: "+l[i].calculateRemainingLeaves(3));
            } else if(i == 1){
                System.out.println("Remaining Leaves: "+ l[i].calculateRemainingLeaves(4));
            } else {
                System.out.println("Remaining Leaves: "+l[i].calculateRemainingLeaves(5));
            }
            System.out.println();
        }
    }
}
