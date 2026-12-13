package Part2.Abstract.Problem4;

abstract class Vehicle {
    String vehicleName;
    String vehicleNum;
    double rentPerDay;
    public Vehicle(String vehicleName, String vehicleNum, double rentPerDay){
        this.vehicleName=vehicleName;
        this.vehicleNum=vehicleNum;
        this.rentPerDay=rentPerDay;
    }
    abstract double calculateRent(int days);
    abstract void displayVehicleType();
    void displayDetails(){
        System.out.println("Vehicle Name:"+vehicleName);
        System.out.println("Vehicle Number:"+vehicleNum);
        System.out.println("Rent Per Day:"+rentPerDay);
    }
}
