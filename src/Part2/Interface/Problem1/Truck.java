package Part2.Interface.Problem1;

public class Truck implements Vehicle{
    @Override
    public void start(){
        System.out.println("Truck started");
    }
    @Override
    public void stop(){
        System.out.println("Truck Stopped");
    }
    @Override
    public void displayVehicleType(){
        System.out.println("VehicleType: Truck");
    }
}
