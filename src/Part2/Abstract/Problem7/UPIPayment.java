package Part2.Abstract.Problem7;

class UPIPayment extends Payment{
    double convenienceFee;
    public UPIPayment(String customerName, double amount, double convenienceFee){
        super(customerName, amount);
        this.convenienceFee=convenienceFee;
    }
    @Override
    double calculateFinalAmount(){
        return amount+convenienceFee;
    }
    @Override
    void processPayment(){
        System.out.println("Payment processed through UPI");
    }
}
