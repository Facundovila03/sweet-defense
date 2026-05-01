package Views;

import Classes.Enemy;
//import javafx.scene.paint.Color;
//import javafx.scene.shape.Rectangle;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/*
public class EnemyView extends Rectangle {
    private final Enemy enemy;

    public EnemyView(Enemy enemy) {
        super(60, 60);
        this.enemy = enemy;
        this.setFill(Color.rgb(112, 82, 2));
    }

    public void update() {
        this.setX(enemy.position.getX() - getWidth() / 2);
        this.setY(enemy.position.getY() - getWidth() / 2);
    }
}
 */

public class EnemyView extends ImageView {
    private final Enemy enemy;

    public EnemyView(Enemy enemy) {
        this.enemy = enemy;

        String spritePath;  // cambia la imagen segun que sea el enemigo
        double size;

        switch (enemy.getType()) {
            case EASY: // marron
                spritePath = "/hormiga_marron.png";
                size = 45;
                break;
            case HARD: // roja
                spritePath = "/hormiga_roja.png";
                size = 55;
                break;
            default: // MEDIUM
                spritePath = "/hormiga_negra.png";
                size = 50;
                break;
        }

        this.setImage(new Image(getClass().getResourceAsStream(spritePath))); // crep que hay que verificar que si se pueda acceder y catchear el error si no se encuentra la imagen
        this.setFitWidth(size);
        this.setFitHeight(size);
        this.setPreserveRatio(true);
    }

    public void update() {
        this.setX(enemy.position.getX() - getFitWidth() / 2);
        this.setY(enemy.position.getY() - getFitHeight() / 2);
    }
}


