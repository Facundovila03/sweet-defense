package Classes;

import java.util.ArrayList;

public class Turret {

    private final TurretType type;
    public final Coordinates position;
    private final ArrayList<Projectile> projectiles;
    private double timeSinceLastShot;

    public Turret(TurretType type, Coordinates position) {
        this.type = type;
        this.position = position;
        this.projectiles = new ArrayList<>();
        this.timeSinceLastShot = getBulletRate();
    }


    public void attack(double dt, ArrayList<Enemy> enemies) {

        for (int i = projectiles.size() - 1; i >= 0; i--) {
            Projectile p = projectiles.get(i);
            p.advance();

            if (!p.isActive()) {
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
        Enemy closest = null;
        double closestDistance = Double.MAX_VALUE; // max num que puede representar un double

        for (Enemy e : enemies) {
            if (!e.isAlive) continue;
            if (e.position == null) continue;

            double distance = position.distance(e.position);
            if (distance <= getRange() && distance < closestDistance) {
                closest = e;
                closestDistance = distance;
            }
        }
        return closest;
    }

    private Projectile createProjectile(Enemy target) {
        if (type == TurretType.STRONG) {
            return new Projectile(position, target, getDamage(), 1);
        } else {
            return new Projectile(position, target, getDamage(), 0);
        }
    }

    public TurretType getType()                   { return type; }
    public int getRange()                         { return type.getRange(); }
    public int getBulletRate()                    { return type.getBulletRate(); }
    public int getDamage()                        { return type.getDamage(); }
    public int getCost()                          { return type.getCost(); }
    public ArrayList<Projectile> getProjectiles() { return projectiles; }
}