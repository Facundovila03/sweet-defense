package Classes;

public class Enemy extends Damageable {
    private final EnemyType type;

    public Coordinates position;

    public Enemy(EnemyType type) {
        super(type.getHealth());
        this.type = type;
    }

    public EnemyType getType() {
        return type;
    }

    public double getDamage() {
        return type.getDamage();
    }

    public double getSpeed() {
        return type.getSpeed();
    }

    public int getReward() {
        return type.getReward();
    }
}

// cumple KISS