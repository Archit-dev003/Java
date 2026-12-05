package P57_Override;

public class AudioPlayer implements MediaPlayer{
    
    @Override
    public void play(String name) {
        System.out.println("Playing audio file: "+name);
    }

    @Override
    public void stop() {
        System.out.println("Audio playback stopped.");
    }
}
