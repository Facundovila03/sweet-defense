package Classes;

import java.util.ArrayList;

public class Level {
    //    private final LevelType type;
    private double spawnTimer;  // cada cuanyto aparece un nuevo zombie
    private int nextEnemy;  // indice del proximo enemigo que spawnee

    private final ArrayList<Enemy> activeEnemies;
    private final ArrayList<Slot> slots;
    private final PlayerBase base;

    private final int levelInt;

    private final ArrayList<Enemy> enemies;
    private final ArrayList<Coordinates> waypoints;

    public Level(ArrayList<Coordinates> waypoints, ArrayList<Enemy> enemies, ArrayList<Slot> slots, PlayerBase base, int lvlInt) {
        this.base = base;
        this.slots = slots;
        this.activeEnemies = new ArrayList<>();
        this.spawnTimer = 0.0;
        this.enemies = enemies;
        this.waypoints = waypoints;
        this.levelInt = lvlInt;
    }

    public int getLevelInt() {
        return levelInt;
    }

    public ArrayList<Enemy> update(double dt) {

        spawnTimer += dt;
        if (nextEnemy < enemies.size()) {
            Enemy newEnemy = enemies.get(nextEnemy);
            if (spawnTimer >= newEnemy.getDelay()) {
                newEnemy.setPosition(this.waypoints.getFirst());
                spawnTimer = 0.0;
                activeEnemies.add(newEnemy);
                nextEnemy++;
            }
        }

        for (Enemy enemy : activeEnemies) {
            enemy.update(dt, waypoints);
        }

        for (Enemy enemy : activeEnemies) {
            if (enemy.hasReachedBase()) {
                base.receiveDamage(enemy.getDamage());
            }
        }

        for (Slot slot : slots) {
            if (slot.isOccupied()) {
                slot.getTurret().attack(dt, activeEnemies);
            }
        }

        ArrayList<Enemy> killedByTurret = new ArrayList<>();
        for (int i = activeEnemies.size() - 1; i >= 0; i--) {
            Enemy enemy = activeEnemies.get(i);

            if (!enemy.isAlive) {
                if (!enemy.hasReachedBase()) {
                    killedByTurret.add(enemy);
                }
                activeEnemies.remove(i);
            }
        }

        return killedByTurret;
    }


    public boolean isBaseDestroyed() {
        return !base.isAlive;
    }

    public boolean isComplete() {
        return nextEnemy >= enemies.size() && activeEnemies.isEmpty();
    }

    public ArrayList<Enemy> getActiveEnemies() {
        return activeEnemies;
    }

    public ArrayList<Slot> getSlots() {
        return slots;
    }

    public PlayerBase getBase() {
        return base;
    }

    public ArrayList<Coordinates> getWaypoints() {
        return waypoints;
    }    // lo dejo porque creo que no esta mal guardarlos aca...
}

