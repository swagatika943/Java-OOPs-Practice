package Part2.Abstract.Problem1;

    class Fan extends Appliance{
    public Fan(String brand, String name){
        super(brand, name);
    }
    @Override
    void turnOn(){
        System.out.println("Fan is running");
    }
}
