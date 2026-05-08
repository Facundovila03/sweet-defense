package Classes;

import java.util.ArrayList;

public class Enemy implements Damageable {

    private final EnemyType type;
    private boolean reachedBase;
    private int currentWaypoint;
    private Coordinates position;
    private final double delay;
    private int health;
    private int maxHealth;

    public Enemy(EnemyType type, double delay) {
        this.health = type.getHealth();
        this.type = type;
        this.reachedBase = false;
        this.delay = delay;
    }

    public Coordinates getPosition() {
        return position;
    }

    public double getDelay() {
        return this.delay;
    }


    public void update(double dt, ArrayList<Coordinates> waypoints) {
        if (isNotAlive()) return;
        this.move(dt, waypoints);
    }

    private void move(double dt, ArrayList<Coordinates> waypoints) {
        if (currentWaypoint >= waypoints.size() - 1) {
            reachBase();
            return;
        }

        Coordinates nextWaypoint = waypoints.get(currentWaypoint + 1);
        double distance = position.distance(nextWaypoint);
        double advance = getSpeed() * dt; // ya viene en segundos

        if (advance >= distance) {
            position = new Coordinates(nextWaypoint.getX(), nextWaypoint.getY());
            currentWaypoint++;
            if (currentWaypoint >= waypoints.size() - 1) {
                reachBase();
            }
        } else {
            double dx = nextWaypoint.getX() - position.getX();
            double dy = nextWaypoint.getY() - position.getY();
            double nx = dx / distance;
            double ny = dy / distance;
            position = new Coordinates(position.getX() + nx * advance, position.getY() + ny * advance);
        }
    }

    private void reachBase() {
        this.reachedBase = true;
        this.health = -1;
    }

    public boolean hasReachedBase() {
        return reachedBase;
    }

    public void setPosition(Coordinates newPos) {
        this.position = newPos;
    }

    public int getCurrentWaypoint() {
        return currentWaypoint;
    }

    public EnemyType getType() {
        return type;
    }

    public int getDamage() {
        return type.getDamage();
    }

    public double getSpeed() {
        return type.getSpeed();
    }

    public int getReward() {
        return type.getReward();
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