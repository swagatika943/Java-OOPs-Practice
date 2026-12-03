package Part2.Polymorphism.Problem12;

public class Main {
    public static void main(String[]args){
        Payment[] p = new Payment[3];
        p[0] = new CreditCardPayment("Swagatika", 100000, "123456789");
        p[1] = new UPIPayment("Ammu", 90000, "ammu@upi");
        p[2] = new NetBankingPayment("Swayan", 899999, "SBI");
        for(int i = 0; i< p.length; i++){
            p[i].displayDetails();
            p[i].processPayment();

            double discount = p[i].calculateDiscount(10);
            double extraDiscount = p[i].calculateDiscount(10,200);
            System.out.println("Discount:"+discount);
            System.out.println("Additional Discount:"+extraDiscount);
            System.out.println("Final Amount:"+(p[i].amount - extraDiscount));
            System.out.println();
        }
        System.out.println("-----Downcasting------");
        Payment p1 = p[0];
        if(p1 instanceof CreditCardPayment){
            CreditCardPayment c = (CreditCardPayment) p1;
            System.out.println("Card Number:" + c.cardNumber);
        }
    }
}
