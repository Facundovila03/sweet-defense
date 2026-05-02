package Views;

import Classes.Turret;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

import java.util.Objects;

public class TurretView extends Rectangle {
    private final Turret turret;

    public TurretView(Turret turret) {
        super(50, 100);
        var position = turret.getPosition();
        this.turret = turret;
        this.setX(position.getX());
        this.setY(position.getY());

        var img = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/assets/raid" + turret.getSprite() + ".png")));
        this.setFill(new ImagePattern(img));
        this.setMouseTransparent(true);
    }

    public Turret getTurret() {
        return turret;
    }
}