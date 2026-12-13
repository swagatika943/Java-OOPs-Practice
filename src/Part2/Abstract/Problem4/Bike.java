package Part2.Abstract.Problem4;

 class Bike extends Vehicle{
     double helmetCharge;
     public Bike(String vehicleName, String vehicleNum, double rentPerDay, double helmetCharge){
         super(vehicleName, vehicleNum, rentPerDay);
         this.helmetCharge=helmetCharge;
     }
     @Override
     double calculateRent(int days){
         return (rentPerDay*days)+helmetCharge;
     }
     @Override
     void displayVehicleType(){
         System.out.println("Vehicle Type: Bike");
     }
}
