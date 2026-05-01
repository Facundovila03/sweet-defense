package Views;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class VictoryView extends VBox {

    public VictoryView(int levelNumber, Runnable onContinue) {
        this.setAlignment(Pos.CENTER);
        this.setSpacing(30);
        this.setStyle("-fx-background-color: #1a1a2e;");
        this.setPrefSize(800, 600);

        Label title = new Label("¡Nivel " + levelNumber + " superado!");
        title.setFont(new Font(36));
        title.setStyle("-fx-text-fill: #f0c040;");

        Button continueBtn = new Button("Siguiente nivel");
        continueBtn.setFont(new Font(16));
        continueBtn.setStyle("-fx-background-color: #f0c040; -fx-text-fill: black; -fx-padding: 10 30;");
        continueBtn.setOnAction(event -> onContinue.run());

        continueBtn.setOnMouseEntered(event -> continueBtn.setStyle("-fx-background-color: #ffd700; -fx-text-fill: black; -fx-padding: 10 30;"));
        continueBtn.setOnMouseExited(event -> continueBtn.setStyle("-fx-background-color: #f0c040; -fx-text-fill: black; -fx-padding: 10 30;"));


        this.getChildren().add(title);
        this.getChildren().add(continueBtn);
    }
}