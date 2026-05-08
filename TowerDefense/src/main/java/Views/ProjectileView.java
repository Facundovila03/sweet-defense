package Views;

import Models.Projectile;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;

public class ProjectileView extends Circle {
    private final Projectile projectile;

    public ProjectileView(Projectile projectile) {
        super(5);
        this.projectile = projectile;

        Image img;
        if (projectile.getColor() == 0) {
            img = ImageManager.getNormalProjectile();
        } else {
            img = ImageManager.getHardProjectile();
        }
        this.setFill(new ImagePattern(img));
    }

    public Projectile getProjectile() {
        return projectile;
    }

    public void update() {
        this.setCenterX(projectile.getPosition().x());
        this.setCenterY(projectile.getPosition().y());
    }
}