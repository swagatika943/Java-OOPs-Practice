package Part2.Interface.Problem1;

public class Main {
   public static void main(String[]args){
       Vehicle[] v= new Vehicle[3];
       v[0]=new Car();
       v[1]=new Bike();
       v[2]=new Truck();
       System.out.println("---Vehicle Management System---");
       for (int i=0; i<v.length; i++){
           v[i].start();
           v[i].stop();
           v[i].displayVehicleType();
           System.out.println();
       }
   }
}
