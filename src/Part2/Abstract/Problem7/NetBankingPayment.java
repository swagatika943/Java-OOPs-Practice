package Part2.Abstract.Problem7;

class NetBankingPayment extends Payment{
    double serviceCharge;
    public NetBankingPayment(String customerName, double amount, double serviceCharge){
        super(customerName, amount);
        this.serviceCharge=serviceCharge;
    }
    @Override
    double calculateFinalAmount(){
        return amount+serviceCharge;
    }
    @Override
    void processPayment(){
        System.out.println("Payment processed through Credit Net Banking");
    }
}
