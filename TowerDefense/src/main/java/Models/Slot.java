package Models;

public class Slot {

    private final Coordinates position;
    private Turret turret;

    public Slot(Coordinates position) {
        this.position = position;
        this.turret = null;
    }


    public boolean isOccupied() {
        return turret != null;
    }

    public void installTurret(Turret newTurret) {
        this.turret = newTurret;
    }

    public Turret getTurret() {
        return turret;
    }

    public Coordinates getPosition() {
        return position;
    }
}