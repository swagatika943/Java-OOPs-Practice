package Part2.Abstract.Problem1;

    class AirConditioner extends Appliance{
    public AirConditioner(String brand, String name){
        super(brand, name);
    }
    @Override
    void turnOn(){
        System.out.println("Air Conditioner is cooling the room");
    }
}
