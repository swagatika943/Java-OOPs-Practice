package Part2.Abstract.Problem7;

class CreditCardPayment extends Payment{
    double transactionFee;
    public CreditCardPayment(String customerName, double amount, double transactionFee){
        super(customerName, amount);
        this.transactionFee=transactionFee;
    }
    @Override
    double calculateFinalAmount(){
        return amount+transactionFee;
    }
    @Override
    void processPayment(){
        System.out.println("Payment processed through Credit Card");
    }
}
