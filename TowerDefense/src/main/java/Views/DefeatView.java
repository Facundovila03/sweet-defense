package Views;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.util.Duration;

public class DefeatView extends VBox {

    public DefeatView(Runnable onBackToMenu) {
        this.setAlignment(Pos.CENTER);
        this.setSpacing(30);
        this.setStyle("-fx-background-image: url('/assets/fondo_blurreado.png'); -fx-background-size: cover;");
        this.setPrefSize(800, 600);

        Font pixelFont = Font.loadFont(getClass().getResourceAsStream("/assets/font.ttf"), 36);
        Label line1 = createTitleLabel("¡La base fue", pixelFont);
        Label line2 = createTitleLabel("destruida!", pixelFont);

        this.getChildren().addAll(line1, line2);

        SoundManager.stopMusic();
        SoundManager.playDefeat();
        PauseTransition pause = new PauseTransition(Duration.seconds(3));
        pause.setOnFinished(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                SoundManager.playMusic();
                onBackToMenu.run();
            }
        });
        pause.play();

    }

    private Label createTitleLabel(String text, Font font) {
        Label label = new Label(text);
        label.setFont(font);
        label.setStyle(
                "-fx-text-fill: " + "#ffffff" + ";" +
                        "-fx-background-color: " + "rgba(255,0,0,1)" + ";" +
                        "-fx-padding: 15 25;" +
                        "-fx-background-radius: 10;"
        );
        return label;
    }
}