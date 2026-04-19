package Classes;

import Views.LevelView;
import Views.MenuView;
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
        var c = new MenuView(game, () -> {
            try {
                showLevel(stage, game);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        Group menu = new Group(c);

        Scene scene = new Scene(menu, 800, 600);
        stage.setTitle("Tower Defender");
        stage.setScene(scene);
        stage.sizeToScene();
        stage.show();

    }

    public void showLevel(Stage stage, Game game) throws IOException {
        var l = new LevelView(game, () -> {
            try {
                showMenu(stage, game);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        Group level = new Group(l);
        Scene scene = new Scene(level, 800, 600);
        stage.setTitle("Tower Defender - Level 1");
        stage.setScene(scene);
        stage.sizeToScene();
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
