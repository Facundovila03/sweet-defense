package Classes;

public class Projectile {

    private static final double GAME_WIDTH = 800;
    private static final double GAME_HEIGHT = 430;
    private static final double HIT_RADIUS = 20.0;
    private static final double SPEED = 5.0;

    private Coordinates position;
    private final Enemy target;
    private final int color;

    private boolean active;
    private final int damage;


    public Projectile(Coordinates startPosition, Enemy target, int damage, int color) {
        double startingX = startPosition.getX() - 20;
        double startingY = startPosition.getY() - 70;
        this.position = new Coordinates(startingX, startingY);
        this.target = target;
        this.damage = damage;
        this.color = color;
        this.active = true;
    }


    public int getColor() {
        return color;
    }

    public void advance() {
        if (!active) return;

        if (target.isNotAlive()) {
            active = false;
            return;
        }

        Coordinates targetPos = target.getPosition();
        if (targetPos == null) {
            active = false;
            return;
        }
        double distance = position.distance(targetPos);

        if (distance <= HIT_RADIUS) {
            target.takeDamage(damage);
            active = false;
            return;
        }

        double dx = targetPos.getX() - position.getX();
        double dy = targetPos.getY() - position.getY();

        double newX = position.getX() + (dx / distance) * SPEED;
        double newY = position.getY() + (dy / distance) * SPEED;
        position = new Coordinates(newX, newY);

        if (newX < 0 || newX > GAME_WIDTH || newY < 0 || newY > GAME_HEIGHT) {
            active = false;
        }
    }

    public Coordinates getPosition() {
        return position;
    }

    public boolean isNotActive() {
        return !active;
    }
}