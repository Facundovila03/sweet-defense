package Classes;

public class PlayerBase extends Damageable {

    public PlayerBase(int health) {
        super(health);
    }

    public void receiveDamage(int damage) {
        takeDamage(damage);
    }
}