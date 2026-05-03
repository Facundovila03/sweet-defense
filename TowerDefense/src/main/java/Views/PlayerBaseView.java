package Views;

import Classes.Coordinates;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

import java.util.Objects;

public class PlayerBaseView extends Rectangle {

    public PlayerBaseView(Coordinates position, int levelInt) {
        super(75, 75);
        System.out.println("Base en: " + position.getX() + ", " + position.getY()); // ← coordenadas
        this.setX(position.getX() - getWidth());
        this.setY(position.getY() - getHeight() / 2);

        var img = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/assets/base" + levelInt + ".png")));
        this.setFill(new ImagePattern(img));
    }


}