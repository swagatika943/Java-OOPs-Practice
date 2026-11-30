package Part2.Polymorphism.Problem7;

public class Main {
    public static void main(String[]args){
        Notification[] n = new Notification[3];
        System.out.println("------------Online Notification System-----------");
        System.out.println();
        n[0] = new EmailNotification("Swagatika", "Your order has been confirmed", "Order Confirmation");
        n[1] = new SMSNotification("Ammu", "Your OTP is 123456", "9876543210");
        n[2] = new PushNotification("Luncy", "You have a new update", "DEVICE101");

        for(int i =0; i<n.length; i++){
            n[i].displayDetails();
            n[i].sendNotification();
            System.out.println();
        }
    }
}
