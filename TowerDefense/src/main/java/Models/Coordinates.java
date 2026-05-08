package Models;

public class Coordinates {
    private final double x;
    private final double y;

    public Coordinates(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double distance(Coordinates other) {
        double dx = this.x - other.getX();
        double dy = this.y - other.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    public Coordinates moveTowards(Coordinates target, double advance) {
        double distance = this.distance(target);
        double dx = target.getX() - this.getX();
        double dy = target.getY() - this.getY();
        double nx = dx / distance;
        double ny = dy / distance;
        return new Coordinates(this.getX() + nx * advance, this.getY() + ny * advance);
    }

}
