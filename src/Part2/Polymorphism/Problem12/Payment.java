package Part2.Polymorphism.Problem12;

public class Payment {
    String customerName;
    double amount;
    public Payment(String customerName, double amount){
        this.customerName=customerName;
        this.amount=amount;
    }
    public double calculateDiscount(double percentage){
        return amount * percentage/100;
    }
    public double calculateDiscount(double percentage, double extraDiscount){
        return (amount * percentage/100) + extraDiscount;
    }
    public void processPayment(){
        System.out.println("Processing general Payment");
    }
    public void displayDetails(){
        System.out.println("Customer: "+customerName);
        System.out.println("Amount: "+amount);
    }
}
