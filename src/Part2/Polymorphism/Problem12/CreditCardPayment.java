package Part2.Polymorphism.Problem12;

public class CreditCardPayment extends Payment {
    String cardNumber;
    public CreditCardPayment(String customerName, double amount, String cardNumber){
        super(customerName, amount);
        this.cardNumber= cardNumber;
    }
    @Override
    public void processPayment(){
        System.out.println("Payment processed using credit Card");
    }
}
