package Views;

import Classes.Game;
import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class LevelView extends VBox {
    private final Game game;

    private AnimationTimer updateLoop;
    private static final long MS_PER_FRAME = 16;

    @FXML
    private Label scoreLabel;

    @FXML
    private Label moneyLabel;

    @FXML
    private Label levelLabel;

    @FXML
    private HBox shop;

    @FXML
    private Pane map;

    @FXML
    private Button backBtn;

    private final MapView mapView;

    private final Runnable onBack;

    public LevelView(Game game, Runnable onBack) throws IOException {
        this.game = game;
        this.onBack = onBack;
        this.mapView = new MapView(game.getLevel());
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/level.fxml"));
        fxmlLoader.setController(this);
        VBox root = fxmlLoader.load();
        this.getChildren().add(root);
    }

    private void updateGame() {
        game.update(MS_PER_FRAME / 1000.0);

        scoreLabel.setText("Score: " + game.getScore());
        moneyLabel.setText("Money: " + game.getMoney());
        levelLabel.setText("Level: " + game.getLevel());
        mapView.update();
    }

    public void initialize() {
        levelLabel.textProperty().setValue("level " + game.getLevel());
        backBtn.setOnAction(event -> {
            onBack.run();
        });

        //? empiezo el timer
        this.updateLoop = new AnimationTimer() {
            static final long NANOSECONDS_PER_FRAME = MS_PER_FRAME * 1_000_000;
            long accumulatedNanos = 0;
            long last = 0;

            @Override
            public void handle(long now) {
                if (last == 0) {
                    last = now;
                }
                long dt = now - last;
                last = now;
                accumulatedNanos += dt;
                while (accumulatedNanos > NANOSECONDS_PER_FRAME) {
                    accumulatedNanos -= NANOSECONDS_PER_FRAME;
                    updateGame();
                }
            }
        };
        this.updateLoop.start();

        //? agrego el mapa a la vista

        map.getChildren().add(mapView);
    }

}
