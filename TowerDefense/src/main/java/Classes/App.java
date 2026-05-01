package Classes;

import Views.LevelView;
import Views.MenuView;
import Views.TotalVictoryView;
import Views.VictoryView;
import Views.DefeatView;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Game game = new Game();
        showMenu(stage, game);
    }

    public void showMenu(Stage stage, Game game) throws IOException {
        Runnable onPlay = new Runnable() {
            @Override
            public void run() {
                try {
                    showLevel(stage, game);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        MenuView c = new MenuView(game, onPlay);
        stage.setTitle("Tower Defender");
        stage.setScene(new Scene(new Group(c), 800, 600));
        stage.sizeToScene();
        stage.show();
    }

    private void showLevel(Stage stage, Game game) throws IOException {
        Runnable onVictory = new Runnable() {
            @Override
            public void run() {
                showVictory(stage, game);
            }
        };

        Runnable onDefeat = new Runnable() {
            @Override
            public void run() {
                showDefeat(stage, game);
            }
        };

        Runnable onTotalVictory = new Runnable() {
            @Override
            public void run() {
                showTotalVictory(stage, game);
            }
        };

        Runnable onBack = new Runnable() {
            @Override
            public void run() {
                showDefeat(stage, game);
            }
        };
        LevelView l = new LevelView(game, onVictory, onDefeat, onTotalVictory, onBack);
        stage.setTitle("Tower Defender - Level " + game.getCurrentLevel());
        stage.getScene().setRoot(new Group(l));
    }

    private void showVictory(Stage stage, Game game) {
        int justFinished = game.getCurrentLevel();
        game.advanceLevel();

        Runnable onContinue = new Runnable() {
            @Override
            public void run() {
                try {
                    showLevel(stage, game);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        VictoryView v = new VictoryView(justFinished, onContinue);
        stage.getScene().setRoot(new Group(v));
    }

    private void showDefeat(Stage stage, Game game) {
        Runnable onBackToMenu = new Runnable() {
            @Override
            public void run() {
                try {
                    showMenu(stage, new Game());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        DefeatView d = new DefeatView(onBackToMenu);
        stage.getScene().setRoot(new Group(d));
    }

    private void showTotalVictory(Stage stage, Game game) {
        Runnable onBackToMenu = new Runnable() {
            @Override
            public void run() {
                try {
                    showMenu(stage, new Game());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        TotalVictoryView tv = new TotalVictoryView(onBackToMenu);
        stage.getScene().setRoot(new Group(tv));
    }

    public static void main(String[] args) {
        launch(args);
    }
}