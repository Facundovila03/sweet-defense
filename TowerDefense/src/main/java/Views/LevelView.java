package Views;

import Classes.Game;
import Classes.Slot;
import Classes.TurretType;
import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;


public class LevelView extends VBox {

    private final Game game;
    private final Runnable onVictory;
    private final Runnable onDefeat;
    private final Runnable onTotalVictory;
    private final Runnable onBack;

    private AnimationTimer updateLoop;
    private static final long MS_PER_FRAME = 16;

    private TurretType selectedTurret;
    private final ArrayList<TurretCardView> turretCards = new ArrayList<>();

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

    public LevelView(Game game, Runnable onVictory, Runnable onDefeat, Runnable onTotalVictory, Runnable onBack) throws IOException {
        this.game = game;
        this.onVictory = onVictory;
        this.onDefeat = onDefeat;
        this.onTotalVictory = onTotalVictory;
        this.onBack = onBack;
        this.mapView = new MapView(game.getLevel(), this::handleSlotClick);
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/level.fxml"));
        fxmlLoader.setController(this);
        VBox root = fxmlLoader.load();
        this.getChildren().add(root);
    }

    public void handleSlotClick(Slot slot) {
        if (selectedTurret == null) return;
        if (game.buyTurret(selectedTurret, slot)) {
            mapView.handleTurretUpdate(slot);
        }
    }

    private void updateGame() {
        game.update(MS_PER_FRAME / 1000.0);

        scoreLabel.setText("Score: " + game.getScore());
        moneyLabel.setText("Money: " + game.getMoney());
        levelLabel.setText("Level: " + game.getCurrentLevel());
        mapView.update();

        if (game.getState() == Game.GameState.LEVEL_VICTORY) {
            updateLoop.stop();
            onVictory.run();
        } else if (game.getState() == Game.GameState.DEFEAT) {
            updateLoop.stop();
            onDefeat.run();
        } else if (game.getState() == Game.GameState.TOTAL_VICTORY) {
            updateLoop.stop();
            onTotalVictory.run();
        }
    }

    public void initialize() {

        shop.setAlignment(javafx.geometry.Pos.CENTER);
        shop.setSpacing(20);

        for (TurretType t : TurretType.values()) {
            TurretCardView card = new TurretCardView(t);
            turretCards.add(card);

            card.setOnMouseClicked(e -> {
                selectedTurret = t;
                for (TurretCardView c : turretCards) {
                    c.setSelected(c == card);
                }
            });

            shop.getChildren().add(card);
        }

        levelLabel.textProperty().setValue("level " + game.getLevel().getLevelInt());

        backBtn.setOnAction(event -> onBack.run());

        this.updateLoop = new AnimationTimer() {
            static final long NANOSECONDS_PER_FRAME = MS_PER_FRAME * 1_000_000;
            long accumulatedNanos = 0;
            long last = 0;

            @Override
            public void handle(long now) {
                if (last == 0) last = now;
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

        map.getChildren().add(mapView);
    }
}