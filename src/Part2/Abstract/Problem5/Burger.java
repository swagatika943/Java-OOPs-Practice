package Part2.Abstract.Problem5;

class Burger extends FoodItem {
    double packagingCharge;
    public Burger(String itemName, double basePrice, double packagingCharge){
        super(itemName, basePrice);
        this.packagingCharge=packagingCharge;
    }
    @Override
    double calculatePrice(int quantity){
        return basePrice*quantity+packagingCharge;
    }
    @Override
    void displayCategory(){
        System.out.println("Category:Burger");
    }
}
