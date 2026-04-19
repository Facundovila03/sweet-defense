package Classes;

public class Game {
    private Level level;
    private int money;
    public int score;

    public Game() {
        this.level = new Level(LevelType.EASY);
        this.money = 100;
        this.score = 0;
    }

    public void update(double dt) {
        level.update(dt);
//        this.score++;
    }


    public Level getLevel() {
        return level;
    }


    public void setLevel(int dif) {
        switch (dif) {
            case 1:
                this.level = new Level(LevelType.EASY);
                break;
            case 2:
                this.level = new Level(LevelType.MEDIUM);
                break;
            case 3:
                this.level = new Level(LevelType.HARD);
                break;
            default:
                throw new IllegalArgumentException("game level must be between 1 and 3");
        }
    }

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public int getScore() {
        return score;
    }
}