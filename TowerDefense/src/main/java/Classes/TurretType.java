package Classes;

public enum TurretType {
    SIMPLE(100, 2000, 1, 50),
    FAST(100, 1000, 1, 75),
    STRONG(100, 2000, 2, 100),
    DISTANT(200, 2000, 1, 125);

    private final int range;
    private final int bulletRate;    // usamos milisegundos!
    private final int damage;
    private final int cost;

    TurretType(int range, int bulletRate, int damage, int cost) {
        this.range = range;
        this.bulletRate = bulletRate;
        this.damage = damage;
        this.cost = cost;
    }

    public int getRange() {
        return range;
    }
    public int getBulletRate() {
        return bulletRate;
    }
    public int getDamage() {
        return damage;
    }
    public int getCost() {
        return cost;
    }
}