package Classes;

import java.util.ArrayList;

public class Level {
    private final LevelType type;

    private double timer;

    private int nextEnemy;

    private int currentWaypointX;

    private ArrayList<Enemy> activeEnemies;

    public Level(LevelType type) {
        this.activeEnemies = new ArrayList<Enemy>();
        this.type = type;
        this.timer = 0.0;
    }

    public ArrayList<Coordinates> getWaypoints() {
        return type.getWaypoints(); // no le veo mucho sentido. conviene guardar aca los waypoints?
    }

    public ArrayList<Enemy> getActiveEnemies() {
        return activeEnemies;
    }

    public void update(double dt) {
        timer += dt;
        if (timer >= type.timing) {
            if (nextEnemy < type.getEnemies().size()) {
                var newEnemy = type.getEnemies().get(nextEnemy);
                newEnemy.setPosition(type.getWaypoints().getFirst());
                timer = 0.0;
                activeEnemies.add(newEnemy);
                nextEnemy++;
            }
        }
        for (Enemy e : activeEnemies) {
            e.update(dt, type.getWaypoints());
        }
        activeEnemies.removeIf(e -> !e.isAlive); // saco los que no estan
    }
}
