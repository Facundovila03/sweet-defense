package Views;

import Classes.Projectile;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;

public class ProjectileView extends Circle {
    private final Projectile projectile;

    public ProjectileView(Projectile projectile) {
        super(5, Color.PINK);
        this.projectile = projectile;

        var img = new Image(getClass().getResourceAsStream("/assets/balas" + projectile.getColor() + ".png"));
        this.setFill(new ImagePattern(img));
    }

    public Projectile getProjectile() {
        return projectile;
    }

    public void update() {
        this.setCenterX(projectile.getPosition().getX());
        this.setCenterY(projectile.getPosition().getY());
    }
}