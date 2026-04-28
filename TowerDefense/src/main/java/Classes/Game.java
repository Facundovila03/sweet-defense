package Classes;

import java.util.ArrayList;

public class Game {

    private static final LevelType[] LEVEL_ORDER = {    // en principio dejo 3, mas adelnate agregamos superhard de ultima
            LevelType.EASY,
            LevelType.MEDIUM,
            LevelType.HARD
    };

    public enum GameState {
        IN_PROGRESS,
        LEVEL_VICTORY,   // si ganaste nivel n podes ir a n + 1 (para cuando termino los n niveles tenemos otro num)
        TOTAL_VICTORY,
        DEFEAT
    }

    private Level level;
    private int currentLevelIndex;
    private int money;
    private int score;
    private GameState state;

    public Game() {
        this.currentLevelIndex = 0;
        this.money = 100;
        this.score = 0;
        this.state = GameState.IN_PROGRESS;
        this.level = createLevel(LEVEL_ORDER[0]);   // siempre arrancamos en easy n1 te cambie ya esto para que no pueda elegur el usuaroio
    }


    public void update(double dt) {
        if (state != GameState.IN_PROGRESS) return;
        ArrayList<Enemy> killed = level.update(dt); // para actualizar los enemigos muerts (solo por torretas asi reclamamos recompensas)

        for (Enemy enemy : killed) {
            money += enemy.getReward();
            score += enemy.getReward();
        }

        if (level.isBaseDestroyed()) {
            state = GameState.DEFEAT;
        } else if (level.isComplete()) {
            if (currentLevelIndex == LEVEL_ORDER.length - 1) {
                state = GameState.TOTAL_VICTORY;
            } else {
                state = GameState.LEVEL_VICTORY;
            }
        }
    }

    public boolean buyTurret(TurretType turret, Coordinates position) {
        if (money < turret.getCost()) {
            return false;
        }
        money -= turret.getCost();
        level.addTurret(new Turret(turret, position));
        return true;
    }

    // aca te vole setLevel - despues borramos este comentario, lo dejo por si queremos probar algo despues, no lo revise mucho:
    /**
     *    public void setLevel(int dif) {
     *         LevelType levelType = switch (dif) {
     *             case 1 -> LevelType.EASY;
     *             case 2 -> LevelType.MEDIUM;
     *             case 3 -> LevelType.HARD;
     *             default -> throw new IllegalArgumentException("El nivel debe ser entre 1 y 3");
     *         };
     *         this.level = createLevel(levelType);
     *         this.money = 100;
     *         this.score = 0;
     *         this.state = GameState.PLAYING;
     *     }
     */

    public void advanceLevel() {
        currentLevelIndex++;
        level = createLevel(LEVEL_ORDER[currentLevelIndex]);
        state = GameState.IN_PROGRESS;
    }

    private Level createLevel(LevelType levelType) {
        Coordinates lastWaypoint = levelType.getWaypoints().getLast();
        PlayerBase base = new PlayerBase(10, lastWaypoint);
        return new Level(levelType, base);
    }

    public Level getLevel()       { return level; }
    public int getMoney()         { return money; }
    public int getScore()         { return score; }
    public GameState getState()   { return state; }
    public int getCurrentLevel()  { return currentLevelIndex + 1; } // este lo vamos a usar para la vista mas que nada pero si no sirve lo sacamos
}