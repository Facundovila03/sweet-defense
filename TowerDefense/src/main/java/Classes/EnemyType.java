package Classes;

public enum EnemyType {
    EASY(1, 1, 40.0, 10, 0),
    MEDIUM(2, 2, 65.0, 20, 1),
    HARD(3, 3, 70.0, 30, 2);

    private final int damage;
    private final int sprite;
    private final int health;
    private final double speed;
    private final int reward;

    EnemyType(int damage, int health, double speed, int reward, int sprite) {
        this.damage = damage;
        this.health = health;
        this.speed = speed;
        this.reward = reward;
        this.sprite = sprite;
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

    public int getSprite() {
        return this.sprite;
    }

}
