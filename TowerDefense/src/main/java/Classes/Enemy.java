package Classes;

import java.util.ArrayList;

public class Enemy extends Damageable {

    private final EnemyType type;
    private boolean reachedBase;
    private int currentWaypoint;
    private Coordinates position;

    private final double delay;

    public Enemy(EnemyType type, double delay) {
        super(type.getHealth());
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
        if (!isAlive) return;
        this.move(dt, waypoints);
    }

    public void move(double dt, ArrayList<Coordinates> waypoints) {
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
        this.isAlive = false;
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
}

// saco isAlive pq la hereda del padre (damageable) --> la teniamos duplicada
// agrego en su lugar un campo bool que nos permita saber si llego a base o no (el enemigo):
//      - si es false murio por torreta --> debemos recibir la rempensa (monedas + puntos)
//      - si es true llego a la base --> debemos recibir su danio :(