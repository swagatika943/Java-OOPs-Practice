package Part2.Interface.Problem2;

public class SmartPhone implements Camera, MusicPlayer, GPS{
    @Override
    public void takePhoto(){
        System.out.println("Taking photo using smartphone");
    }
    @Override
    public void recordVideo(){
        System.out.println("Recording video");
    }
    @Override
    public void playMusic(){
        System.out.println("Playing music");
    }
    @Override
    public void stopMusic(){
        System.out.println("Music stopped");
    }
    @Override
    public void showLocation(){
        System.out.println("Displaying current location");
    }
}
