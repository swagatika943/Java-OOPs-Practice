package Part2.Abstract.Problem5;

class Biryani extends FoodItem {
    double deliveryCharge;
    public Biryani(String itemName, double basePrice, double deliveryCharge){
        super(itemName, basePrice);
        this.deliveryCharge=deliveryCharge;
    }
    @Override
    double calculatePrice(int quantity){
        return basePrice*quantity+deliveryCharge;
    }
    @Override
    void displayCategory(){
        System.out.println("Category:Biryani");
    }
}
