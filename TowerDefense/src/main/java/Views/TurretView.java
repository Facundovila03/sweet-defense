package Views;

import Classes.Turret;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

import java.util.Objects;

public class TurretView extends Rectangle {
    private final Turret turret;

    public TurretView(Turret turret) {
        super(35, 70);
        var position = turret.getPosition();
        this.turret = turret;
        double slotSize = 70;
        double turretW = 50;
        double turretH = 70;
        this.setX(position.getX() - 20);
        this.setY(position.getY() - 70);

        var img = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/assets/raid" + turret.getSprite() + ".png")));
        this.setFill(new ImagePattern(img));
        this.setMouseTransparent(true);
    }

    public Turret getTurret() {
        return turret;
    }
}