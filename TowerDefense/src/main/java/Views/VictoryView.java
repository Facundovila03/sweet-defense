package Views;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.animation.PauseTransition;
import javafx.util.Duration;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class VictoryView extends VBox {

    public VictoryView(int levelNumber, Runnable onContinue) {
        this.setAlignment(Pos.CENTER);
        this.setSpacing(30);
        this.setStyle("-fx-background-image: url('/assets/fondo_blurreado.png'); -fx-background-size: cover;");
        this.setPrefSize(800, 600);

        Font pixelFont = Font.loadFont(getClass().getResourceAsStream("/assets/font.ttf"), 36);
        Label line1 = createTitleLabel("¡Nivel " + levelNumber, pixelFont, "#ffffff", "rgba(157,255,68,0.75)");
        Label line2 = createTitleLabel("superado!", pixelFont, "#ffffff", "rgba(157,255,68,0.75)");

        this.getChildren().addAll(line1, line2);

        PauseTransition pause = new PauseTransition(Duration.seconds(3));
        pause.setOnFinished(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                onContinue.run();
            }
        });
        pause.play();
    }

    private Label createTitleLabel(String text, Font font, String textColor, String bgColor) {
        Label label = new Label(text);
        label.setFont(font);
        label.setStyle(
                "-fx-text-fill: " + textColor + ";" +
                        "-fx-background-color: " + bgColor + ";" +
                        "-fx-padding: 15 25;" +
                        "-fx-background-radius: 10;"
        );
        return label;
    }
}