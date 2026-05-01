package Views;

import Classes.Enemy;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class EnemyView extends ImageView {
    private final Enemy enemy;

    public EnemyView(Enemy enemy) {
        this.enemy = enemy;

        String spritePath;  // cambia la imagen segun que sea el enemigo
        double size;

        switch (enemy.getType()) {
            case EASY: // marron
                spritePath = "/assets/hormiga_marron.png";
                size = 45;
                break;
            case HARD: // roja
                spritePath = "/assets/hormiga_roja.png";
                size = 55;
                break;
            default: // MEDIUM
                spritePath = "/assets/hormiga_negra.png";
                size = 50;
                break;
        }

        this.setImage(new Image(getClass().getResourceAsStream(spritePath))); // crep que hay que verificar que si se pueda acceder y catchear el error si no se encuentra la imagen
        this.setFitWidth(size);
        this.setFitHeight(size);
        this.setPreserveRatio(true);
    }

    public Enemy getEnemy() {
        return enemy;
    }

    public void update() {
        this.setX(enemy.getPosition().getX() - getFitWidth() / 2);
        this.setY(enemy.getPosition().getY() - getFitHeight() / 2);
    }
}


