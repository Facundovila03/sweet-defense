package Views;

import javafx.scene.image.Image;

import java.util.Objects;

public class ImageManager {
    //enemigos
    private static final Image easyEnemy = load("/assets/hormiga_marron.png");
    private static final Image mediumEnemy = load("/assets/hormiga_negra.png");
    private static final Image hardEnemy = load("/assets/hormiga_roja.png");
    //projectiles
    private static final Image normalProjectile = load("/assets/balas0.png");
    private static final Image hardProjectile = load("/assets/balas1.png");


    private static Image load(String path) {
        return new Image(Objects.requireNonNull(ImageManager.class.getResourceAsStream(path)));
    }

    public static Image getEasyEnemy() {
        return easyEnemy;
    }

    public static Image getMediumEnemy() {
        return mediumEnemy;
    }

    public static Image getHardEnemy() {
        return hardEnemy;
    }

    public static Image getNormalProjectile() {
        return normalProjectile;
    }

    public static Image getHardProjectile() {
        return hardProjectile;
    }
}