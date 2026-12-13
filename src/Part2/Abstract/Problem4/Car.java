package Part2.Abstract.Problem4;

 class Car extends Vehicle{
    double insuranceCharge;
    public Car(String vehicleName, String vehicleNum, double rentPerDay, double insuranceCharge){
        super(vehicleName, vehicleNum, rentPerDay);
        this.insuranceCharge=insuranceCharge;
    }
    @Override
    double calculateRent(int days){
        return (rentPerDay*days)+insuranceCharge;
    }
    @Override
    void displayVehicleType(){
        System.out.println("Vehicle Type: Car");
    }
}
