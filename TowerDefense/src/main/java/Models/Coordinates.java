package Models;

public record Coordinates(double x, double y) {

    public double distance(Coordinates other) {
        double dx = this.x - other.x();
        double dy = this.y - other.y();
        return Math.sqrt(dx * dx + dy * dy);
    }

    public Coordinates moveTo(Coordinates target, double advance) {
        double distance = this.distance(target);
        double dx = target.x() - this.x();
        double dy = target.y() - this.y();
        double nx = dx / distance;
        double ny = dy / distance;
        return new Coordinates(this.x() + nx * advance, this.y() + ny * advance);
    }

}
