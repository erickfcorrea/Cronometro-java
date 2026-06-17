import javax.sound.sampled.*;
import java.io.File;

public class Alarme {

    public static void tocar() {

        try {

            File arquivo = new File("assets/som.wav");

            AudioInputStream audio =
                    AudioSystem.getAudioInputStream(arquivo);

            Clip clip = AudioSystem.getClip();

            clip.open(audio);

            clip.start();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}