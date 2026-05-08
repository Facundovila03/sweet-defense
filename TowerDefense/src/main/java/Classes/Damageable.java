package Classes;

public interface Damageable {

    void takeDamage(int damage);

    int getHealth();

    boolean isNotAlive();

    int getMaxHealth();
}