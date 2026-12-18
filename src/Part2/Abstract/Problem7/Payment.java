package Part2.Abstract.Problem7;

abstract class Payment {
    String customerName;
    double amount;
    public Payment(String customerName, double amount){
        this.customerName=customerName;
        this.amount=amount;
    }
    abstract double calculateFinalAmount();
    abstract void processPayment();
    void displayPaymentDetails(){
        System.out.println("Customer Name:"+customerName);
        System.out.println("Amount:"+ amount);
    }
}
