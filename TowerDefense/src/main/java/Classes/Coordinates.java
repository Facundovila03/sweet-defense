package Classes;

public class Coordinates {
    private double x;
    private double y;

    public Coordinates(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void setX(int newX) {
        this.x = newX;
    }

    public void setY(int newY) {
        this.y = newY;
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

    public Coordinates add(Coordinates other) {
        double newX = this.x + other.getX();
        double newY = this.y + other.getY();
        return new Coordinates(newX, newY);
    }

    public Coordinates add(double constant) {
        double newX = this.x + constant;
        double newY = this.y + constant;
        return new Coordinates(newX, newY);
    }

    public Coordinates getPosition() {
        return null;
    }
}