package Classes;

public class Coordinates {
    private int x;
    private int y;
    private boolean outOfScope;

    public Coordinates(int x, int y) {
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

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public double distance(Coordinates otro) {
        double dx = this.x - otro.getX();
        double dy = this.y - otro.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }
}
