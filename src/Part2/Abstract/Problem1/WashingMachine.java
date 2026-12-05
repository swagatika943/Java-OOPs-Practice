package Part2.Abstract.Problem1;

    class WashingMachine extends Appliance{
    public WashingMachine(String brand, String name){
        super(brand, name);
    }
    @Override
    void turnOn(){
        System.out.println("Washing Machine is washing clothes");
    }
}
