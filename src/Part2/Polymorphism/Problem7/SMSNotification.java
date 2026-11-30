package Part2.Polymorphism.Problem7;

public class SMSNotification extends Notification{
    String phoneNumber;
    public SMSNotification(String recipient, String message, String phoneNumber){
        super(recipient, message);
        this.phoneNumber=phoneNumber;
    }
    @Override
    public void sendNotification(){
        System.out.println("Sending SMS Notification to "+phoneNumber);
    }
}
