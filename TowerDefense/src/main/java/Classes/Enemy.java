package Classes;

import java.util.ArrayList;

public class Enemy extends Damageable {
    private final EnemyType type;

    public boolean isAlive;
    private int currentWaypoint;

    public Coordinates position;

    public Enemy(EnemyType type) {
        super(type.getHealth());
        this.type = type;
        this.isAlive = true;
    }

    public void update(double dt, ArrayList<Coordinates> waypoints) {
        // supongo que aca tengo que ver si me golpearon o no?
        this.move(dt, waypoints);
    }

    public void move(double dt, ArrayList<Coordinates> waypoints) {
        if (currentWaypoint >= waypoints.size() - 1) {
            explotar();
            return;
        }
        var nextWaypoint = waypoints.get(currentWaypoint + 1);
        var distance = position.distance(nextWaypoint);
        var avance = getSpeed() * dt;

        if (avance >= distance) {
            position = new Coordinates(nextWaypoint.getX(), nextWaypoint.getY());
            currentWaypoint++;
            if (currentWaypoint >= waypoints.size() - 1) {
                explotar();
            }
        } else {
            double dx = nextWaypoint.getX() - position.getX();
            double dy = nextWaypoint.getY() - position.getY();
            double nx = dx / distance;
            double ny = dy / distance;
            position = new Coordinates(
                    position.getX() + nx * avance,
                    position.getY() + ny * avance
            );
        }


    }

    public void explotar() {
        //no se, hace daño
        isAlive = false;
    }

    public void setPosition(Coordinates newPos) {
        this.position = newPos;
    }

    public EnemyType getType() {
        return type;
    }

    public double getDamage() {
        return type.getDamage();
    }

    public double getSpeed() {
        return type.getSpeed();
    }


    public int getReward() {
        return type.getReward();
    }
}

// cumple KISS