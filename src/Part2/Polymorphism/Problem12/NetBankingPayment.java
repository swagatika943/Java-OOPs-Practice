package Part2.Polymorphism.Problem12;

public class NetBankingPayment extends Payment {
    String bankName;
    public NetBankingPayment(String customerName, double amount, String bankName){
        super(customerName, amount);
        this.bankName=bankName;
    }
    @Override
    public void processPayment() {
        System.out.println("Payment processed using Net Banking");
    }
}
