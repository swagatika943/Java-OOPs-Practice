package Part2.Abstract.Problem5;

class Pizza extends FoodItem{
    double cheeseCharge;
    public Pizza(String itemName, double basePrice, double cheeseCharge){
        super(itemName, basePrice);
        this.cheeseCharge=cheeseCharge;
    }
    @Override
    double calculatePrice(int quantity){
        return basePrice * quantity+cheeseCharge;
    }
    @Override
    void displayCategory(){
        System.out.println("Category:Pizza");
    }
}
