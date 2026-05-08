package Views;

import Models.Enemy;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class EnemyView extends Group {
    private final Enemy enemy;
    private final Rectangle healthBarFill;

    private static final double BAR_WIDTH = 36;
    private static final double BAR_HEIGHT = 5;
    private static final double BAR_OFFSET_Y = 6;
    private final ImageView imageView;

    public EnemyView(Enemy enemy) {
        this.enemy = enemy;
        this.imageView = getImageView(enemy);

        Rectangle healthBarBg = new Rectangle(BAR_WIDTH, BAR_HEIGHT);
        healthBarBg.setFill(Color.DARKGRAY);
        healthBarBg.setArcWidth(3);
        healthBarBg.setArcHeight(3);

        healthBarFill = new Rectangle(BAR_WIDTH, BAR_HEIGHT);
        healthBarFill.setFill(Color.LIMEGREEN);
        healthBarFill.setArcWidth(3);
        healthBarFill.setArcHeight(3);

        this.getChildren().addAll(imageView, healthBarBg, healthBarFill);
        update();
    }

    private static ImageView getImageView(Enemy enemy) {
        Image img;
        double size = switch (enemy.getType()) {
            case EASY -> {
                img = ImageManager.getEasyEnemy();
                yield 45;
            }
            case MEDIUM -> {
                img = ImageManager.getMediumEnemy();
                yield 50;
            }
            case HARD -> {
                img = ImageManager.getHardEnemy();
                yield 55;
            }
        };
        var imageView = new ImageView(img);
        imageView.setFitWidth(size);
        imageView.setFitHeight(size);
        imageView.setPreserveRatio(true);
        return imageView;
    }

    public Enemy getEnemy() {
        return enemy;
    }

    public void update() {
        double x = enemy.getPosition().x() - imageView.getFitWidth() / 2;
        double y = enemy.getPosition().y() - imageView.getFitHeight() / 2;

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
