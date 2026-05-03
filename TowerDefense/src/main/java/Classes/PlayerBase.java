package Classes;

public class PlayerBase extends Damageable {

    private final Coordinates position;

    public PlayerBase(int health, Coordinates position) {
        super(health);
        this.position = position;
    }

    public void receiveDamage(int damage) {
        takeDamage(damage);
    }


}