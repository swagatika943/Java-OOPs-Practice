package Part2.Interface.Problem2;

public class Main {
    public static void main(String[]args){
        System.out.println("----Smart Device Management System----");
        SmartPhone s = new SmartPhone();
        s.takePhoto();
        s.recordVideo();
        s.playMusic();
        s.stopMusic();
        s.showLocation();
    }
}
