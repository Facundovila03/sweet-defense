package Classes;

import java.io.IOException;
import java.util.ArrayList;

public class Game {
    private static final int TOTAL_LEVELS = 3;

    public enum GameState {
        IN_PROGRESS,
        LEVEL_VICTORY,   // si ganaste nivel n podes ir a n + 1 (para cuando termino los n niveles tenemos otro num)
        TOTAL_VICTORY,
        DEFEAT
    }

    private Level level;
    private int money;
    private int score;
    private GameState state;

    public Game() throws IOException {
        this.money = 100;
        this.score = 0;
        this.state = GameState.IN_PROGRESS;
        this.level = createLevel(1);   // siempre arrancamos en easy n1 te cambie ya esto para que no pueda elegur el usuaroio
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
            if (getCurrentLevel() == TOTAL_LEVELS) {
                state = GameState.TOTAL_VICTORY;
            } else {
                state = GameState.LEVEL_VICTORY;
            }
        }
    }

    public boolean buyTurret(TurretType type, Slot slot) {
        if (money < type.getCost()) {
            return false;
        }
        money -= type.getCost();
        slot.installTurret(new Turret(type, slot.getPosition()));
        return true;
    }

    public void setLevel(int levelInt) throws IOException {
        this.level = createLevel(levelInt);
        this.money = level.getInitialMoney();
        this.score = 0;
        this.state = GameState.IN_PROGRESS;
    }

    private Level createLevel(int levelInt) throws IOException {
        try {
            return LevelLoader.load("Level" + levelInt + ".xml");
        } catch (Exception e) {
            System.out.println("ERROR cargando nivel: " + e.getMessage());
            e.printStackTrace();
            throw new IOException("Error cargando el nivel: " + e.getMessage());
        }
    }


    public Level getLevel() {
        return level;
    }

    public int getMoney() {
        return money;
    }

    public int getScore() {
        return score;
    }

    public boolean isLevelWon() {
        return state == GameState.LEVEL_VICTORY;
    }

    public boolean isDefeated() {
        return state == GameState.DEFEAT;
    }

    public boolean isTotalVictory() {
        return state == GameState.TOTAL_VICTORY;
    }

    public int getCurrentLevel() {
        return level.getLevelInt();
    } // este lo vamos a usar para la vista mas que nada pero si no sirve lo sacamos
}