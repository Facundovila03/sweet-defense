package Views;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.util.Objects;

public class SoundManager {
    private static final double MENU_VOLUME = 0.5;
    private static final double LEVEL_VOLUME = 0.1;
    private static final AudioClip enemyDeath = load("/assets/sounds/enemyDeath.wav");
    private static final AudioClip enemySpawn = load("/assets/sounds/enemySpawn.mp3");
    private static final AudioClip turretPlacement = load("/assets/sounds/turretPlacement.mp3");
    private static final AudioClip levelVictory = load("/assets/sounds/levelVictory.mp3");
    private static final AudioClip defeat = load("/assets/sounds/defeat.mp3");
    private static final AudioClip totalWin = load("/assets/sounds/totalWin.mp3");

    private static MediaPlayer music;


    private static AudioClip load(String path) {
        return new AudioClip(Objects.requireNonNull(SoundManager.class.getResource(path)).toExternalForm());
    }

    public static void playEnemyDeath() {
        enemyDeath.play(0.09);
    }

    public static void playEnemySpawn() {
        enemySpawn.play();
    }

    public static void playTurretPlacement() {
        turretPlacement.play(0.5);
    }

    public static void playLevelVictory() {
        levelVictory.play();
    }

    public static void playDefeat() {
        defeat.play();
    }

    public static void playTotalWin() {
        totalWin.play();
    }

    //! muscia en loop

    public static void playMusic() {
        String path = Objects.requireNonNull(SoundManager.class.getResource("/assets/sounds/music.mp3")).toExternalForm();
        music = new MediaPlayer(new Media(path));
        music.setCycleCount(MediaPlayer.INDEFINITE);
        music.play();
    }

    public static void stopMusic() {
        if (music != null) music.stop();
    }

    public static void setLevelVolume() {
        if (music != null) music.setVolume(LEVEL_VOLUME);
    }

    public static void setMenuVolume() {
        if (music != null) music.setVolume(MENU_VOLUME);
    }
}
