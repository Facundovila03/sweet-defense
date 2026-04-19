package Classes;

public enum TurretType {
    SIMPLE(50, 2.0, 1, 50),
    FAST(50, 1.5, 1, 75),
    STRONG(50, 2.0, 2, 100),
    DISTANT(100, 2.0, 1, 100);

    private final int range;
    private final double bulletRate;
    private final int damage;
    private final int cost;

    TurretType(int range, double bulletRate, int damage, int cost) {
        this.range = range;
        this.bulletRate = bulletRate;
        this.damage = damage;
        this.cost = cost;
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

    public int getCost() {
        return cost;
    }
}
