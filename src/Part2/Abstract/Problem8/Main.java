package Part2.Abstract.Problem8;

public class Main {
    public static void main(String[]args){
        HospitalStaff[] h = new HospitalStaff[3];
        h[0] = new Doctor("Swagatika", 111, 50000, 500, 20);
        h[1]= new Nurse("Ammu", 222, 30000, 5000);
        h[2]= new Receptionist("Kookie", 333,25000, 3000);
        System.out.println("----Hospital Staff Management System----");
        for(int i=0; i< h.length; i++){
            h[i].displayDetails();
            h[i].performDuty();
            System.out.println("Final Sal:"+h[i].calculateSalary());
            System.out.println();
        }
    }
}
