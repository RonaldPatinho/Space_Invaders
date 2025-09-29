package elementos;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Audio {

    /**Atributo clip**/
    private Clip clip;

    /**Constructor de Audio para inicializar y cargar los sonidos del juego**/
    public Audio(String sonido) {

        try {
            AudioInputStream audio
                    = AudioSystem.getAudioInputStream(getClass().getResource(sonido));
            clip = AudioSystem.getClip();
            clip.open(audio);
        } catch (Exception e) {
        }
    }

    /**Metodo clip que consulta el objeto y retorna**/
    public Clip getClip() {
        return clip;
    }
    public void play() {
        clip.start();
    }
    public void stop() {
        clip.stop();
    }
    
    /**Metodo estatico playSound para reproducir un sonido en especifico**/
    public static void playSound(String sonido) {
        Audio s = new Audio(sonido);
        s.play();
    }
}
