package Classes;

import java.util.ArrayList;

public class Level {
    private final ArrayList<Coordinates> waypoints;
    private final ArrayList<Enemy> enemies;
    private double spawnTimer;
    private int nextEnemy;
    private final int initialMoney;
    private final ArrayList<Enemy> activeEnemies;
    private final ArrayList<Slot> slots;
    private final PlayerBase base;

    private final int levelInt;

    public Level(ArrayList<Coordinates> waypoints, ArrayList<Enemy> enemies, ArrayList<Slot> slots, PlayerBase base, int lvlInt, int initialMoney) {
        this.initialMoney = initialMoney;
        this.slots = slots;
        this.activeEnemies = new ArrayList<>();
        this.base = base;
        this.spawnTimer = 0.0;
        this.enemies = enemies;
        this.waypoints = waypoints;
        this.levelInt = lvlInt;
    }


    public ArrayList<Enemy> update(double dt) {

        spawnTimer += dt;
        if (spawnTimer >= getNextDelay()) {
            if (nextEnemy < enemies.size()) {
                Enemy newEnemy = enemies.get(nextEnemy);
                newEnemy.setPosition(waypoints.getFirst());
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
                base.takeDamage(enemy.getDamage());
            }
        }

        if (isBaseDestroyed()) {
            activeEnemies.clear();
            return new ArrayList<>();
        }

        for (Slot slot : slots) {
            if (slot.isOccupied()) {
                slot.getTurret().attack(dt, activeEnemies);
            }
        }

        ArrayList<Enemy> killedByTurret = new ArrayList<>();
        for (int i = activeEnemies.size() - 1; i >= 0; i--) {
            Enemy enemy = activeEnemies.get(i);
            if (enemy.isNotAlive()) {
                if (!enemy.hasReachedBase()) {
                    killedByTurret.add(enemy);
                }
                activeEnemies.remove(i);
            }
        }
        return killedByTurret;
    }

    private double getNextDelay() {
        if (nextEnemy < enemies.size()) {
            return enemies.get(nextEnemy).getDelay();
        }
        return Double.MAX_VALUE;
    }

    public int getLevelInt() {
        return levelInt;
    }

    public boolean isBaseDestroyed() {
        return base.isNotAlive();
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

    public int getInitialMoney() {
        return initialMoney;
    }

    public ArrayList<Coordinates> getWaypoints() {
        return waypoints;
    }

    public PlayerBase getBase() {
        return base;
    }
}
