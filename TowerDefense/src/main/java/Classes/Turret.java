package Classes;

import java.util.ArrayList;

public class Turret {

    private final TurretType type;
    private final Coordinates position;
    private final ArrayList<Projectile> projectiles;
    private double timeSinceLastShot;

    public Turret(TurretType type, Coordinates position) {
        this.type = type;
        this.position = position;
        this.projectiles = new ArrayList<>();
        this.timeSinceLastShot = getBulletRate();
    }

    public Coordinates getPosition() {
        return position;
    }

    public void attack(double dt, ArrayList<Enemy> enemies) {

        for (int i = projectiles.size() - 1; i >= 0; i--) {
            Projectile p = projectiles.get(i);
            p.advance();

            if (p.isNotActive()) {
                projectiles.remove(i);
            }
        }

        timeSinceLastShot += dt;
        if (timeSinceLastShot >= getBulletRate()) {
            Enemy target = findTarget(enemies);
            if (target != null) {
                projectiles.add(createProjectile(target));
                timeSinceLastShot = 0;
            }
        }
    }

    private Enemy findTarget(ArrayList<Enemy> enemies) {
        Enemy mostAdvanced = null;
        int highestWaypoint = -1;

        for (Enemy enemy : enemies) {
            if (enemy.isNotAlive()) continue;
            if (enemy.getPosition() == null) continue;

            double distance = position.distance(enemy.getPosition());
            if (distance <= getRange() && enemy.getCurrentWaypoint() > highestWaypoint) {
                mostAdvanced = enemy;
                highestWaypoint = enemy.getCurrentWaypoint();
            }
        }
        return mostAdvanced;
    }

    private Projectile createProjectile(Enemy target) {
        if (type == TurretType.STRONG) {
            return new Projectile(position, target, getDamage(), 1);
        } else {
            return new Projectile(position, target, getDamage(), 0);
        }
    }

    public int getRange() {
        return type.getRange();
    }

    public double getBulletRate() {
        return type.getBulletRate();
    }

    public int getDamage() {
        return type.getDamage();
    }

    public int getCost() {
        return type.getCost();
    }

    public int getSprite() {
        return type.getSprite();
    }

    public ArrayList<Projectile> getProjectiles() {
        return projectiles;
    }
}