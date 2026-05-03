package Classes;

import Views.*;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    private Stage stage;
    private Game game;

    @Override
    public void start(Stage stage) throws IOException {
        this.stage = stage;
        this.game = new Game();
        SoundManager.playMusic();
        SoundManager.setMenuVolume();
        try {
            showMenu();
        } catch (Exception e) {
            showError(e);
        }
    }

    public void showMenu() throws IOException {
        Runnable onPlay = () -> {
            try {
                showLevel();
            } catch (IOException e) {
                showError(e);
            }
        };
        MenuView c = new MenuView(onPlay);
        stage.setTitle("Tower Defender");
        stage.setScene(new Scene(new Group(c), 800, 600));
        stage.sizeToScene();
        stage.setResizable(false);
        stage.show();
    }

    private void showLevel() throws IOException {
        SoundManager.setLevelVolume();
        Runnable onVictory = () -> {
            try {
                showVictory(stage, game);
            } catch (Exception e) {
                showError(e);
            }
        };
        Runnable onBack = () -> {
            try {
                showVictory(stage, game);
            } catch (IOException e) {
                showError(e);
            }
        };
        LevelView l = new LevelView(game, onVictory,
                this::showDefeat,
                this::showTotalVictory,
                onBack
        );


//        LevelView l = new LevelView(game, onVictory, onDefeat, onTotalVictory, onBack);
        stage.setTitle("Tower Defender - Level " + game.getCurrentLevel());
        stage.getScene().setRoot(new Group(l));
    }

    private void showVictory(Stage stage, Game game) throws IOException {
        int justFinished = game.getCurrentLevel();
        game.setLevel(justFinished + 1);

        Runnable onContinue = () -> {
            try {

                showLevel();
            } catch (IOException e) {
                showError(e);
            }
        };
        VictoryView v = new VictoryView(justFinished, onContinue);
        stage.getScene().setRoot(new Group(v));
    }

    private void showDefeat() {
        Runnable onBackToMenu = () -> {
            try {
                showMenu();
            } catch (IOException e) {
                showError(e);
            }
        };
        DefeatView d = new DefeatView(onBackToMenu);
        stage.getScene().setRoot(new Group(d));
    }

    private void showTotalVictory() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        SoundManager.stopMusic();
        SoundManager.playTotalWin();
        alert.setTitle("Ganaste");
        alert.setHeaderText("Felicitaciones!");
        alert.getDialogPane().setStyle("-fx-background-color: #d88282;");
        alert.getDialogPane().lookup(".content.label").setStyle("-fx-text-fill: #df8989; -fx-font-size: 18px;");
        alert.setOnHidden(_ -> {
            try {
                showMenu();
            } catch (IOException e) {
                showError(e);
            }
        });
        alert.show();
    }

    private void showError(Exception e) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Error al cargar el nivel");
        alert.setContentText(e.getMessage());
        alert.setOnHidden(_ -> Platform.exit());
        alert.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}