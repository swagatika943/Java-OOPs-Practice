package Part2.Abstract.Problem11;

abstract class LibraryItem {
    String itemName;
    int itemId;
    double price;
    public LibraryItem(String itemName, int itemId, double price){
        this.itemName=itemName;
        this.itemId=itemId;
        this.price=price;
    }
    abstract double calculateLateFine(int lateDays);
    abstract void displayItemType();

    void displayDetails() {
        System.out.println("ItemName: "+itemName);
        System.out.println("ItemId: "+itemId);
        System.out.println("Price: "+price);
    }
}
