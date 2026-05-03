package Views;

import Classes.Coordinates;
import Classes.PlayerBase;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

import java.util.Objects;

public class PlayerBaseView extends Group {

    private final PlayerBase base;
    private final Rectangle healthBarFill;
    private final Rectangle sprite;

    private static final double BAR_WIDTH = 60;
    private static final double BAR_HEIGHT = 7;
    private static final double BAR_OFFSET_Y = 8;
    private static final double W = 75;
    private static final double H = 75;

    public PlayerBaseView(Coordinates position, int levelInt, PlayerBase base) {
        this.base = base;

        double x = position.getX() - W;
        double y = position.getY() - H / 2;

        sprite = new Rectangle(W, H);
        sprite.setX(x);
        sprite.setY(y);
        var img = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/assets/base" + levelInt + ".png")));
        sprite.setFill(new ImagePattern(img));

        // barra de vida: barra gris y fill verde
        Rectangle healthBarBg = new Rectangle(BAR_WIDTH, BAR_HEIGHT);
        healthBarBg.setFill(Color.DARKGRAY);
        healthBarBg.setArcWidth(3);
        healthBarBg.setArcHeight(3);
        healthBarBg.setX(x + (W - BAR_WIDTH) / 2);
        healthBarBg.setY(y - BAR_HEIGHT - BAR_OFFSET_Y);

        healthBarFill = new Rectangle(BAR_WIDTH, BAR_HEIGHT);
        healthBarFill.setFill(Color.LIMEGREEN);
        healthBarFill.setArcWidth(3);
        healthBarFill.setArcHeight(3);
        healthBarFill.setX(x + (W - BAR_WIDTH) / 2);
        healthBarFill.setY(y - BAR_HEIGHT - BAR_OFFSET_Y);

        this.getChildren().addAll(sprite, healthBarBg, healthBarFill);
    }

    public void update() {
        double pct = (double) base.getHealth() / base.getMaxHealth();
        healthBarFill.setWidth(BAR_WIDTH * pct);
        healthBarFill.setFill(pct > 0.5 ? Color.LIMEGREEN : pct > 0.25 ? Color.YELLOW : Color.RED);
    }
}