package Classes;

import java.util.ArrayList;

public class Enemy extends Damageable {

    private final EnemyType type;
    private boolean reachedBase;
    private int currentWaypoint;

    public Coordinates position;

    public Enemy(EnemyType type) {
        super(type.getHealth());
        this.type = type;
        this.reachedBase = false;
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

        var nextWaypoint = waypoints.get(currentWaypoint + 1);
        var distance = position.distance(nextWaypoint);
        var advance = getSpeed() * dt;

        if (advance >= distance) {
            position = new Coordinates(nextWaypoint.getX(), nextWaypoint.getY());
            currentWaypoint++;
            if (currentWaypoint >= waypoints.size() - 1) {
                reachBase();
            }
        } else {        // revisar cuenta!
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


    public boolean hasReachedBase() { return reachedBase; }

    public void setPosition(Coordinates newPos) { this.position = newPos; }


    public EnemyType getType() { return type; }

    public int getDamage() { return type.getDamage(); }

    public double getSpeed() { return type.getSpeed(); }

    public int getReward() { return type.getReward(); }
}

// saco isAlive pq la hereda del padre (damageable) --> la teniamos duplicada
// agrego en su lugar un campo bool que nos permita saber si llego a base o no (el enemigo):
//      - si es false murio por torreta --> debemos recibir la rempensa (monedas + puntos)
//      - si es true llego a la base --> debemos recibir su danio :(
