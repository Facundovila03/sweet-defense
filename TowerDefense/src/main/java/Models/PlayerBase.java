package Models;

public class PlayerBase implements Damageable {

    private int health;
    private final int maxHealth;

    public PlayerBase(int health) {
        this.health = health;
        this.maxHealth = health;
    }

    @Override
    public void takeDamage(int damage) {
        this.health = Math.max(0, health - damage);
    }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public boolean isNotAlive() {
        return health <= 0;
    }

    @Override
    public int getMaxHealth() {
        return maxHealth;
    }
}