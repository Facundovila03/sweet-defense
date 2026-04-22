package Classes;

public enum EnemyType {
    EASY(1, 1, 50.0, 10),
    MEDIUM(2, 2, 75.0, 20),
    HARD(3, 3, 100.0, 30);

    private final int damage;
    private final int health;
    private final double speed;
    private final int reward;

    EnemyType(int damage, int health, double speed, int reward) {
        this.damage = damage;
        this.health = health;
        this.speed = speed;
        this.reward = reward;
    }

    public int getDamage() {
        return this.damage;
    }

    public int getHealth() {
        return this.health;
    }

    public double getSpeed() {
        return this.speed;
    }

    public int getReward() {
        return this.reward;
    }

}
