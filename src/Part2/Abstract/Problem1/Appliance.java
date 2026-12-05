package Part2.Abstract.Problem1;

abstract class Appliance {
    String brand;
    String model;
    public Appliance(String brand, String model){
        this.brand=brand;
        this.model=model;
    }
    abstract void turnOn();
    void displayDetails(){
        System.out.println("Brand:"+brand);
        System.out.println("Model:"+model);
    }
}
