package Classes;

import Views.*;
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
        Runnable onPlay = () -> {
            try {
                showLevel(stage, game);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        };
        MenuView c = new MenuView(onPlay);
        stage.setTitle("Tower Defender");
        stage.setScene(new Scene(new Group(c), 800, 600));
        stage.sizeToScene();
        stage.show();
    }

    private void showLevel(Stage stage, Game game) throws IOException {
        Runnable onVictory = () -> showVictory(stage, game);

        Runnable onDefeat = () -> showDefeat(stage);

        Runnable onTotalVictory = () -> showTotalVictory(stage, game);

        Runnable onBack = () -> showVictory(stage, game);
        LevelView l = new LevelView(game, onVictory, onDefeat, onTotalVictory, onBack);
        stage.setTitle("Tower Defender - Level " + game.getCurrentLevel());
        stage.getScene().setRoot(new Group(l));
    }

    private void showVictory(Stage stage, Game game) {
        int justFinished = game.getCurrentLevel();
        game.setLevel(justFinished + 1);

        Runnable onContinue = () -> {
            try {
                showLevel(stage, game);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        };
        VictoryView v = new VictoryView(justFinished, onContinue);
        stage.getScene().setRoot(new Group(v));
    }

    private void showDefeat(Stage stage) {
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
        Runnable onBackToMenu = () -> {
            try {
                showMenu(stage, new Game());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        };
        TotalVictoryView tv = new TotalVictoryView(onBackToMenu);
        stage.getScene().setRoot(new Group(tv));
    }

    public static void main(String[] args) {
        launch(args);
    }
}