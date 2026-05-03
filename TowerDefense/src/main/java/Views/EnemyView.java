package Views;

import Classes.Enemy;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.Objects;

public class EnemyView extends Group {
    private final Enemy enemy;
    private final ImageView imageView;
    private final Rectangle healthBarFill;

    private static final double BAR_WIDTH = 36;
    private static final double BAR_HEIGHT = 5;
    private static final double BAR_OFFSET_Y = 6; // píxeles sobre el sprite

    public EnemyView(Enemy enemy) {
        this.enemy = enemy;

        String spritePath;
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

        imageView = new ImageView(new Image(Objects.requireNonNull(getClass().getResourceAsStream(spritePath))));
        imageView.setFitWidth(size);
        imageView.setFitHeight(size);
        imageView.setPreserveRatio(true);

        // fondo gris de la barra
        Rectangle healthBarBg = new Rectangle(BAR_WIDTH, BAR_HEIGHT);
        healthBarBg.setFill(Color.DARKGRAY);
        healthBarBg.setArcWidth(3);
        healthBarBg.setArcHeight(3);

        // relleno verde
        healthBarFill = new Rectangle(BAR_WIDTH, BAR_HEIGHT);
        healthBarFill.setFill(Color.LIMEGREEN);
        healthBarFill.setArcWidth(3);
        healthBarFill.setArcHeight(3);

        this.getChildren().addAll(imageView, healthBarBg, healthBarFill);
        update();
    }

    public Enemy getEnemy() {
        return enemy;
    }

    public void update() {
        double x = enemy.getPosition().getX() - imageView.getFitWidth() / 2;
        double y = enemy.getPosition().getY() - imageView.getFitHeight() / 2;

        imageView.setX(x);
        imageView.setY(y);

        double barX = x + (imageView.getFitWidth() - BAR_WIDTH) / 2;
        double barY = y - BAR_HEIGHT - BAR_OFFSET_Y;

        Rectangle bg = (Rectangle) this.getChildren().get(1);
        bg.setX(barX);
        bg.setY(barY);

        double pct = (double) enemy.getHealth() / enemy.getMaxHealth();
        healthBarFill.setWidth(BAR_WIDTH * pct);
        healthBarFill.setX(barX);
        healthBarFill.setY(barY);
        healthBarFill.setFill(pct > 0.5 ? Color.LIMEGREEN : pct > 0.25 ? Color.YELLOW : Color.RED);
    }
}
