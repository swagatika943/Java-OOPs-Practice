package Part2.Interface.Problem1;

public class Car implements Vehicle{
    @Override
    public void start(){
        System.out.println("Car started");
    }
    @Override
    public void stop(){
        System.out.println("Car Stopped");
    }
    @Override
    public void displayVehicleType(){
        System.out.println("VehicleType: Car");
    }
}
