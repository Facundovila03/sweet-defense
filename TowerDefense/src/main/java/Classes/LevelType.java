package Classes;

import java.util.ArrayList;

public enum LevelType {
    EASY(createCoordinates(new int[]{
            0, 300,
            200, 100,
            500, 100,
            500, 400,
            750, 400}), createEnemies(1), 2000, 1),
    MEDIUM(createCoordinates(new int[]{
            0, 150,
            300, 150,
            300, 400,
            600, 400,
            600, 150,
            800, 150
    }), createEnemies(2), 1500, 2),
    HARD(createCoordinates(new int[]{
            0, 400,
            200, 400,
            200, 150,
            400, 150,
            400, 400,
            600, 400,
            600, 150,
            800, 150
    }), createEnemies(3), 500, 3);

    private final ArrayList<Coordinates> waypoints;
    private final ArrayList<Enemy> enemies;
    public final int timing;
    public final int numLevel;  // viola encapsulamiento, cumple KISS y YAGNI

    LevelType(ArrayList<Coordinates> waypoints, ArrayList<Enemy> enemies, int timing, int numLevel) {
        this.waypoints = waypoints;
        this.enemies = enemies;
        this.timing = timing;
        this.numLevel = numLevel;
    }

    public ArrayList<Coordinates> getWaypoints() {
        return waypoints;
    }

    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }

    private static ArrayList<Coordinates> createCoordinates(int[] xy) {
        ArrayList<Coordinates> res = new ArrayList<>();
        for (int i = 0; i < xy.length; i += 2) {
            res.add(new Coordinates(xy[i], xy[i + 1]));
        }
        return res;
    }

    public int getNumLevel() {
        return numLevel;
    }

    private static ArrayList<Enemy> createEnemies(int level) {
        var res = new ArrayList<Enemy>();
        for (int i = 0; i < level + 6; i++) {
            res.add(new Enemy(EnemyType.EASY, 2.0));
        }
        for (int i = 0; i < level + 3; i++) {
            res.add(new Enemy(EnemyType.MEDIUM, 2.0));
        }
        for (int i = 0; i < level + 2; i++) {
            res.add(new Enemy(EnemyType.HARD, 2.0));
        }
        return res;
    }
}