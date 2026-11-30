package Part2.Polymorphism.Problem7;

public class PushNotification extends Notification{
    String deviceId;
    public PushNotification(String recipient, String message, String deviceId){
        super(recipient, message);
        this.deviceId=deviceId;
    }
    @Override
    public void sendNotification(){
        System.out.println("Sending Push Notification to "+deviceId);
    }
}
