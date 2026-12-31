package Part2.Abstract.Problem11;

class DVD extends LibraryItem{
    double finePerDay;
    public DVD(String itemName, int itemId, double price, double finePerDay){
        super(itemName, itemId, price);
        this.finePerDay=finePerDay;
    }
    @Override
    double calculateLateFine(int lateDays){
        return finePerDay * lateDays;
    }
    @Override
    void displayItemType(){
        System.out.println("Item type: DVD");
    }
}
