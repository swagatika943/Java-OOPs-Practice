package Part2.Abstract.Problem1;

public class Main {
    public static void main(String[]args){
        Appliance[] a = new Appliance[3];
        System.out.println("------Appliance Management System--------");
        a[0]= new Fan("Havells","F100");
        a[1]= new WashingMachine("LG", "WM200");
        a[2]= new AirConditioner("Samsung", "AC300");
        for(int i = 0; i< a.length; i++){
            a[i].displayDetails();
            a[i].turnOn();
            System.out.println();
        }
    }
}
