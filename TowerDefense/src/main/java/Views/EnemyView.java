package Views;

import Classes.Enemy;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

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