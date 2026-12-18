package Part2.Abstract.Problem7;

public class Main {
    public static void main(String[]args){
        Payment[] p = new Payment[3];
        p[0]= new CreditCardPayment("Swagatika", 5000, 100);
        p[1]= new UPIPayment("Ammu", 3000, 20);
        p[2]= new NetBankingPayment("Luncy", 7000, 50);
        System.out.println("-----Online Payment Management System-----");
        for(int i=0; i< p.length; i++){
            p[i].displayPaymentDetails();
            System.out.println("Final Amount:"+p[i].calculateFinalAmount());
            p[i].processPayment();
            System.out.println();
        }
    }
}
