package Part2.Abstract.Problem11;

class Book extends LibraryItem {
    double finePerDay;
    public Book(String itemName, int itemId, double price, double finePerDay){
        super(itemName, itemId, price);
        this.finePerDay=finePerDay;
    }
    @Override
    double calculateLateFine(int lateDays){
        return finePerDay * lateDays;
    }
    @Override
    void displayItemType(){
        System.out.println("Item type: Book");
    }
}
