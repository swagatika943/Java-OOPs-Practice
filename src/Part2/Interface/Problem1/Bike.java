package Part2.Interface.Problem1;

public class Bike implements Vehicle{
    @Override
    public void start(){
        System.out.println("Bike started");
    }
    @Override
    public void stop(){
        System.out.println("Bike Stopped");
    }
    @Override
    public void displayVehicleType(){
        System.out.println("VehicleType: Bike");
    }
}
