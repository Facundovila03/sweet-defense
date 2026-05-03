package Classes;

public class Projectile {

    private static final double GAME_WIDTH = 800;
    private static final double GAME_HEIGHT = 600;
    private static final double HIT_RADIUS = 20.0;  // radio: si el enemigo esta mas cerca que hit_rad --> proyectil impacta (falta definir bien el numero pero si son 60x60 creo que 20 esta bien)
    private static final double SPEED = 5.0;

    private Coordinates position;
    private final Enemy target;
    private final int color;    // @facu esto es una asignacion para la vista, segun el color la vista sabe que danio y speed tiene la bala, los colores van de 0 a 1 las torretas potentes tienen color (1) != al de las otras...

    private boolean active;        // false = ya impacto o salio del mapa
    private final int damage;      // danio que aplica al impactar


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

        // calculo direccion del enemigo al que tiene que impactar la bala:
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

        // si no impacta --> hay que seguir avanzando
        double dx = targetPos.getX() - position.getX();
        double dy = targetPos.getY() - position.getY();

        double newX = position.getX() + (dx / distance) * SPEED;
        double newY = position.getY() + (dy / distance) * SPEED;
        position = new Coordinates(newX, newY);

        // caso si la bala salio del frame...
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