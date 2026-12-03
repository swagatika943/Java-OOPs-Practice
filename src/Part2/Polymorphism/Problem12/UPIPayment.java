package Part2.Polymorphism.Problem12;

public class UPIPayment extends Payment{
    String upiId;
    public UPIPayment(String customerName, double amount, String upiId){
        super(customerName, amount);
        this.upiId = upiId;
    }
    @Override
    public void processPayment(){
        System.out.println("Payment processed using UPI");
    }
}
