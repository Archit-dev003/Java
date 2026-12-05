package P57_Override;

public class VideoPlayer implements MediaPlayer{

    @Override
    public void play(String name) {
        System.out.println("Playing video file: "+name);
    }

    @Override
    public void stop() {
       System.out.println("Video playback stopped.");
    }
}
