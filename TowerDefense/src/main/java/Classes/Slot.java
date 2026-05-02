package Classes;

public class Slot {

    private final Coordinates position;
    private Turret turret;
    private Turret lastTurret = null;

    public Slot(Coordinates position) {
        this.position = position;
        this.turret = null;
    }

    //! polimorfismo
    public Slot(Coordinates position, Turret initialTurret) {   // entiendo que alguna torreta puede venir desde el xml, si no me acuerdo mal la consigna dice que nosotros elegimos (podemos poner torretas en el nivel mas facil y despues que el user se arregle solo)
        this.position = position;
        this.turret = initialTurret;
    }

    public boolean isOccupied() {
        return turret != null;
    }

    public void installTurret(Turret newTurret) {
        this.lastTurret = this.turret;
        this.turret = newTurret;
    }

    public Turret getLastTurret() {
        return lastTurret;
    }

    public Turret getTurret() {
        return turret;
    }

    public Coordinates getPosition() {
        return position;
    }
}