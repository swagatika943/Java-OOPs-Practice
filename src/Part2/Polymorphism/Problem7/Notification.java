package Part2.Polymorphism.Problem7;

public class Notification{
    String recipient;
    String message;

    public Notification(String recipient, String message){
        this.recipient=recipient;
        this.message=message;
    }
    public void sendNotification(){
        System.out.println("Sending general notification");
    }
    public void displayDetails(){
        System.out.println("Recipient:"+recipient);
        System.out.println("Message:"+message);
    }
}
