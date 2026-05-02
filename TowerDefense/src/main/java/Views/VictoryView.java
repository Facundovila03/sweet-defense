package Views;

import javafx.animation.PauseTransition;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.util.Duration;

public class VictoryView extends VBox {

    public VictoryView(int levelNumber, Runnable onContinue) {

        this.setAlignment(Pos.CENTER);
        this.setSpacing(30);
        this.setStyle("-fx-background-image: url('/assets/fondo_blurreado.png'); -fx-background-size: cover;");
        this.setPrefSize(800, 600);

        Font pixelFont = Font.loadFont(getClass().getResourceAsStream("/assets/font.ttf"), 36);
        Label line1 = createTitleLabel("¡Nivel " + levelNumber, pixelFont);
        Label line2 = createTitleLabel("superado!", pixelFont);

        this.getChildren().addAll(line1, line2);
        SoundManager.stopMusic();
        SoundManager.playLevelVictory();
        PauseTransition pause = new PauseTransition(Duration.seconds(3));
        pause.setOnFinished(event -> {
            SoundManager.playMusic();
            onContinue.run();
        });
        pause.play();
    }

    private Label createTitleLabel(String text, Font font) {
        Label label = new Label(text);
        label.setFont(font);
        label.setStyle(
                "-fx-text-fill: " + "#ffffff" + ";" +
                        "-fx-background-color: " + "rgba(157,255,68,0.75)" + ";" +
                        "-fx-padding: 15 25;" +
                        "-fx-background-radius: 10;"
        );
        return label;
    }
}