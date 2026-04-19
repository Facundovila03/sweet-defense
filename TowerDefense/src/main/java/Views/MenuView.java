package Views;

import Classes.Game;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class MenuView extends VBox {
    @FXML
    private Button playBtn;
    @FXML
    private Button exitBtn;
    @FXML
    private ComboBox<Integer> levelSelector;

    private final Runnable onPlay;

    private final Game game;

    public MenuView(Game game, Runnable onPlay) throws IOException {
        this.game = game;
        this.onPlay = onPlay;
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/menu.fxml"));
        fxmlLoader.setController(this);
        VBox root = fxmlLoader.load();
        this.getChildren().add(root);

    }

    @FXML
    private void initialize() {
        levelSelector.getItems().addAll(1, 2, 3);
        levelSelector.setOnAction(event -> {
            if (levelSelector.getValue() != null) {
                game.setLevel(levelSelector.getValue());
            }
        });
        playBtn.setOnAction(event -> {
            onPlay.run();
        });
        exitBtn.setOnAction(e -> {
            System.exit(0);
        });
    }
}