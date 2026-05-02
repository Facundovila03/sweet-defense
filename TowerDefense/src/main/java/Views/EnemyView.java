package Views;

import Classes.Enemy;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Objects;

public class EnemyView extends ImageView {
    private final Enemy enemy;

    public EnemyView(Enemy enemy) {
        this.enemy = enemy;

        String spritePath;  // cambia la imagen segun que sea el enemigo
        double size = switch (enemy.getType()) {
            case EASY -> {
                spritePath = "/assets/hormiga_marron.png";
                yield 45;
            }
            case HARD -> {
                spritePath = "/assets/hormiga_roja.png";
                yield 55;
            }
            default -> {
                spritePath = "/assets/hormiga_negra.png";
                yield 50;
            }
        };

        this.setImage(new Image(Objects.requireNonNull(getClass().getResourceAsStream(spritePath)))); // crep que hay que verificar que si se pueda acceder y catchear el error si no se encuentra la imagen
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


