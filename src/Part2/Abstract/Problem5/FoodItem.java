package Part2.Abstract.Problem5;

abstract class FoodItem {
    String itemName;
    double basePrice;
    public FoodItem(String itemName, double basePrice){
        this.itemName=itemName;
        this.basePrice=basePrice;
    }
    abstract double calculatePrice(int quantity);
    abstract void displayCategory();
    void displayDetails(){
        System.out.println("Item Name:"+itemName);
        System.out.println("Base Price:"+basePrice);
    }
}
