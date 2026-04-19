package Classes;

public class Game {
    private int level;
    private int money;
    public int score;

    public Game() {
        this.level = 1;
        this.money = 100;
        this.score = 0;
    }

    public void update() {
        this.score++;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level < 1 || level > 3) {
            throw new IllegalArgumentException("Level");
        }
        this.level = level;
        System.out.printf("el nivel del juego ahora es %d\n", this.level);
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