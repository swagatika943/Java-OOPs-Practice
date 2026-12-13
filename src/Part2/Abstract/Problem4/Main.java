package Part2.Abstract.Problem4;

public class Main {
    public static void main(String[]args){
        Vehicle[] v = new Vehicle[3];
        v[0]= new Car("BMW", "0D2AJ765", 3000, 1000);
        v[1]= new Bike("Royal Enfield", "OD02CD5678", 1000, 200);
        v[2]= new Truck("Tata", "OD02EF9012", 5000, 1500);
        System.out.println("------Vehicle Rental Management System------");
        for (int i=0; i< v.length; i++){
            v[i].displayVehicleType();
            v[i].displayDetails();
            System.out.println("Total Rent:"+v[i].calculateRent(3));
            System.out.println();
        }
    }
}
