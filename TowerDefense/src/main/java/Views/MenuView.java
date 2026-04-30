package Views;

import Classes.Game;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class MenuView extends VBox {
    @FXML
    private Button playBtn;
    @FXML
    private Button exitBtn;
    @FXML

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
        playBtn.setOnAction(e -> {
            onPlay.run();
        });
        exitBtn.setOnAction(e -> {
            System.exit(0);
        });
    }
}