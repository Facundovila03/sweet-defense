package Models;

public enum TurretType {
    SIMPLE(100, 2.0, 1, 50, 0, 0),
    FAST(100, 1.0, 1, 75, 1, 0),
    STRONG(100, 2.0, 2, 100, 2, 1),
    DISTANT(200, 2.0, 1, 125, 3, 0);

    private final int range;
    private final double bulletRate;
    private final int sprite;
    private final int damage;
    private final int cost;
    private final int projectileColor;

    TurretType(int range, double bulletRate, int damage, int cost, int sprite, int projectileColor) {
        this.range = range;
        this.bulletRate = bulletRate;
        this.damage = damage;
        this.cost = cost;
        this.sprite = sprite;
        this.projectileColor = projectileColor;
    }

    public int getRange() {
        return range;
    }

    public double getBulletRate() {
        return bulletRate;
    }

    public int getDamage() {
        return damage;
    }

    public int getSprite() {
        return sprite;
    }

    public int getCost() {
        return cost;
    }

    public int getProjectileColor() {
        return projectileColor;
    }
}