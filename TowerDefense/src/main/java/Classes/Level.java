package Classes;

import java.util.ArrayList;

public class Level {
    private final LevelType type;
    private double spawnTimer;  // cada cuanyto aparece un nuevo zombie
    private int nextEnemy;  // indice del proximo enemigo que spawnee

    private final ArrayList<Enemy> activeEnemies;
    private final ArrayList<Turret> turrets;
    private final PlayerBase base;

    public Level(LevelType type, PlayerBase base) {
        this.type = type;
        this.base = base;
        this.activeEnemies = new ArrayList<>();
        this.turrets = new ArrayList<>();
        this.spawnTimer = 0.0;
    }


    public ArrayList<Enemy> update(double dt) {

        spawnTimer += dt;
        if (spawnTimer >= type.timing) {
            if (nextEnemy < type.getEnemies().size()) {
                Enemy newEnemy = type.getEnemies().get(nextEnemy);
                newEnemy.setPosition(type.getWaypoints().getFirst());
                spawnTimer = 0.0;
                activeEnemies.add(newEnemy);
                nextEnemy++;
            }
        }

        for (Enemy enemy : activeEnemies) {
            enemy.update(dt, type.getWaypoints());
        }

        for (Enemy enemy : activeEnemies) {
            if (enemy.hasReachedBase()) {
                base.receiveDamage(enemy.getDamage());
            }
        }

        for (Turret turret : turrets) {
            turret.attack(dt, activeEnemies);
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


    public void addTurret(Turret turret) { turrets.add(turret); }

    public boolean isBaseDestroyed() { return !base.isAlive; }

    public boolean isComplete() {
        return nextEnemy >= type.getEnemies().size() && activeEnemies.isEmpty();
    }

    public ArrayList<Enemy> getActiveEnemies()  { return activeEnemies; }
    public ArrayList<Turret> getTurrets()        { return turrets; }
    public PlayerBase getBase()                  { return base; }
    public ArrayList<Coordinates> getWaypoints() { return type.getWaypoints(); }    // lo dejo porque creo que no esta mal guardarlos aca...
}