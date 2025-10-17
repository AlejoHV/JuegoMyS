
package juegodetgs;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.File;
import java.io.IOException;
import javax.sound.sampled.FloatControl;


public class Sonidos {
    private Clip clip;

    public Sonidos() {
        try {
            //File audioFile = new File("C:\\Users\\USUARIO\\Desktop\\JuegoDeTGS\\src\\botones arcade\\MainTheme.wav");
            File audioFile = new File("C:\\Users\\FAMILIA\\Documents\\NetBeansProjects\\JuegoDeTGS\\src\\botones arcade\\MainTheme.wav");
            clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(audioFile));
            
        } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
      
    }
 public void pausar() {
    if (clip != null && clip.isRunning()) {
        clip.stop();
    }
}

    public void reproducirInfinitamente() {
        while (true) {
            clip.setFramePosition(0); // Reiniciar al principio del sonido
            clip.start();
            clip.drain(); // Esperar hasta que se termine de reproducir
        }
    }

        public void MainTheme(int volume) {
        if (clip != null) {
            FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            
            float min = gainControl.getMinimum();
            float max = gainControl.getMaximum();
            float range = max - min;
            float gain = (range * volume / 100.0f) + min;
            
            gainControl.setValue(gain);
            clip.start();
   
        }
        
    }
            
        public void MainTheme2(int volume) {
        if (clip != null) {
            FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            
            float min = gainControl.getMinimum();
            float max = gainControl.getMaximum();
            float range = max - min;
            float gain = (range * volume / 100.0f) + min;
            
            gainControl.setValue(gain);
            clip.start();
            
        }
      
    }

    public void ClickMouse() {
        try {
            //File audioFile = new File("C:\\Users\\USUARIO\\Desktop\\JuegoDeTGS\\src\\botones arcade\\arcade 1.wav");
            File audioFile = new File("C:\\Users\\FAMILIA\\Documents\\NetBeansProjects\\JuegoDeTGS\\src\\botones arcade\\arcade 1.wav");
            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(audioFile));
            clip.start();
        } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
    }
    
    public void SalirSonido() {
        try {
            //File audioFile = new File("C:\\Users\\USUARIO\\Desktop\\JuegoDeTGS\\src\\botones arcade\\tono 1.WAV");
            File audioFile = new File("C:\\Users\\FAMILIA\\Documents\\NetBeansProjects\\JuegoDeTGS\\src\\botones arcade\\tono 1.WAV");
            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(audioFile));
            clip.start();
        } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
    }
    
    public void ErrorSonido(){
        try {
            //File audioFile = new File("C:\\Users\\USUARIO\\Desktop\\JuegoDeTGS\\src\\botones arcade\\beep 11.wav");
            File audioFile = new File("C:\\Users\\FAMILIA\\Documents\\NetBeansProjects\\JuegoDeTGS\\src\\botones arcade\\beep 11.wav");
            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(audioFile));
            clip.start();
        } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
     
    }
    
    public void ingresarSonido(){
          try {
            //File audioFile = new File("C:\\Users\\USUARIO\\Desktop\\JuegoDeTGS\\src\\botones arcade\\video game 1.wav");
            File audioFile = new File("C:\\Users\\FAMILIA\\Documents\\NetBeansProjects\\JuegoDeTGS\\src\\botones arcade\\video game 1.wav");
            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(audioFile));
            clip.start();
        } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
    }
    
        public void MainTheme(){
          try {
            //File audioFile = new File("C:\\Users\\USUARIO\\Desktop\\JuegoDeTGS\\src\\botones arcade\\MainTheme.wav");
            File audioFile = new File("C:\\Users\\FAMILIA\\Documents\\NetBeansProjects\\JuegoDeTGS\\src\\botones arcade\\MainTheme.wav");
            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(audioFile));
            clip.start();
        } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
    }

}
