package Classes;

import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.util.ArrayList;

public class Game {
    private static final int TOTAL_LEVELS = 3;

    public enum GameState {
        IN_PROGRESS,
        LEVEL_VICTORY,
        TOTAL_VICTORY,
        DEFEAT
    }

    private Level level;
    private int money;
    private int score;
    private GameState state;

    public Game() {
        this.money = 100;
        this.score = 0;
        this.state = GameState.IN_PROGRESS;
        this.level = null;
    }

    public void update(double dt) {
        if (state != GameState.IN_PROGRESS) return;

        ArrayList<Enemy> killed = level.update(dt);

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
        } catch (IOException | ParserConfigurationException | SAXException e) {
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
    }
}