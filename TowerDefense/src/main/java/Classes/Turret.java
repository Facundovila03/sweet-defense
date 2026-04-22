package Classes;

public class Turret {

    private final TurretType type;
    public final Coordinates position;

    public Turret(TurretType type, Coordinates position) {
        this.type = type;
        this.position = position;
    }

    public TurretType getType() {
        return type;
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
}
