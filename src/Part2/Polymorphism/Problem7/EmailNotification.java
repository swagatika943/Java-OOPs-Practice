package Part2.Polymorphism.Problem7;

public class EmailNotification extends Notification{
    String subject;
    public EmailNotification(String recipient, String message, String subject){
        super(recipient, message);
        this.subject=subject;
    }
    @Override
    public void sendNotification(){
        System.out.println("Sending Email Notification to "+ recipient);
    }
}
