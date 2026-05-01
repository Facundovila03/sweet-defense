package Views;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class TotalVictoryView extends VBox {

    public TotalVictoryView(Runnable onBackToMenu) {
        this.setAlignment(Pos.CENTER);
        this.setSpacing(30);
        this.setStyle("-fx-background-color: #1a1a2e;");
        this.setPrefSize(800, 600);

        Label title = new Label("¡Felicitaciones!");
        title.setFont(new Font(42));
        title.setStyle("-fx-text-fill: #f0c040;");

        Button menuBtn = new Button("Volver al menú");
        menuBtn.setFont(new Font(16));
        menuBtn.setStyle("-fx-background-color: #f0c040; -fx-text-fill: black; -fx-padding: 10 30;");
        menuBtn.setOnAction(event -> onBackToMenu.run());

        menuBtn.setOnMouseEntered(event -> menuBtn.setStyle("-fx-background-color: #ffd700; -fx-text-fill: black; -fx-padding: 10 30;"));
        menuBtn.setOnMouseExited(event -> menuBtn.setStyle("-fx-background-color: #f0c040; -fx-text-fill: black; -fx-padding: 10 30;"));

        this.getChildren().add(title);
        this.getChildren().add(menuBtn);
    }
}
