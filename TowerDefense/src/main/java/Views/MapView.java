package Views;

import Classes.Coordinates;
import Classes.Enemy;
import Classes.Level;
import Classes.Slot;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polyline;

import java.util.ArrayList;

public class MapView extends Pane {

    private final Level level;

    private ArrayList<EnemyView> enemiesOnScreen;

    public final Polyline path;

    public MapView(Level level) {
        this.level = level;
        this.setPrefSize(800, 430);
        this.enemiesOnScreen = new ArrayList<>();
        double[] doubleCoordinates = toDoubleArray(level.getWaypoints());
        this.path = new Polyline(doubleCoordinates);
        this.getChildren().add(path);
        loadSlots();
    }

    private void loadSlots() {
        for (Slot s : this.level.getSlots()) {
            getChildren().add(new SlotView(s));
        }
    }

    private double[] toDoubleArray(ArrayList<Coordinates> waypoints) {
        double[] res = new double[waypoints.size() * 2];
        for (int i = 0; i < waypoints.size(); i++) {
            res[i * 2] = waypoints.get(i).getX();
            res[i * 2 + 1] = waypoints.get(i).getY();
        }
        return res;
    }

    public void update() {
        var activeEnemies = level.getActiveEnemies();
        // por cda enemigo q esta vivo, lo ponemos en pantalla (renderizamos)
        for (Enemy _ : activeEnemies) {
            if (enemiesOnScreen.size() < level.getActiveEnemies().size()) {
                Enemy nuevo = level.getActiveEnemies().getLast();
                EnemyView ev = new EnemyView(nuevo);
                enemiesOnScreen.add(ev);
                this.getChildren().add(ev);
            }
        }
        for (EnemyView ev : enemiesOnScreen) {
            ev.update();
        }
    }

    public void initializePath() {
        path.setStroke(Color.SADDLEBROWN);
        path.setStrokeWidth(40);
        path.setFill(Color.TRANSPARENT);

    }
}