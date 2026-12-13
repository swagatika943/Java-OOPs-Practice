package Part2.Abstract.Problem4;

 class Truck extends Vehicle{
     double loadingCharge;
     public Truck(String vehicleName, String vehicleNum, double rentPerDay, double loadingCharge){
         super(vehicleName, vehicleNum, rentPerDay);
         this.loadingCharge=loadingCharge;
     }
     @Override
     double calculateRent(int days){
         return (rentPerDay*days)+loadingCharge;
     }
     @Override
     void displayVehicleType(){
         System.out.println("Vehicle Type: Truck");
     }
}
