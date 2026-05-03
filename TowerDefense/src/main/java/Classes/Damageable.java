package Classes;

public class Damageable {

    private int health;
    private boolean isAlive;
    private final int maxHealth;

    public Damageable(int health) {
        this.health = health;
        this.isAlive = true;
        this.maxHealth = health;
    }

    public void takeDamage(int damage) {
        int newHealth = this.health - damage;
        if (newHealth <= 0) {
            this.health = 0;
            this.isAlive = false;
        } else {
            this.health = newHealth;
        }

    }

    public int getHealth() {
        return health;
    }

    public boolean isNotAlive() {
        return !isAlive;
    }

    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    public int getMaxHealth() { return maxHealth; }
}