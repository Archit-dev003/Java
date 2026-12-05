package P57_Override;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose Player:");
        System.out.println("1. Audio");
        System.out.println("2. Video");
        System.out.print("Choice: ");
        int choice = sc.nextInt();

        if(choice>2 || choice<1)
        {
            System.out.println("Invalid player choice!");
            sc.close();
            return;
        }

        System.out.print("Enter file name: ");
        String input = sc.next();
        System.out.println();
        MediaPlayer audio = new AudioPlayer();
        MediaPlayer video = new VideoPlayer();

        switch (choice) {
            case 1:
                audio.play(input);
                audio.stop();
                break;
            case 2:
                video.play(input);
                video.stop();
                break;
            default:
                System.out.println("Enter a valid choice!");
                break;
        }
        sc.close();
    }
}
