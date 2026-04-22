package Classes;

public class Coordinates {
    private double x;
    private double y;
    private boolean outOfScope;

    public Coordinates(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // dejo los setters y getters pero no se si los voy a necesitar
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

    public double distance(Coordinates otro) {
        double dx = this.x - otro.getX();
        double dy = this.y - otro.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    public Coordinates add(Coordinates otro) {
        double newX = this.x + otro.getX();
        double newY = this.y + otro.getY();
        return new Coordinates(newX, newY);
    }

    public Coordinates add(double constant) {
        double newX = this.x + constant;
        double newY = this.y + constant;
        return new Coordinates(newX, newY);
    }
}
