package Views;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.Objects;

public class MenuView extends VBox {
    @FXML
    private Button playBtn;
    @FXML
    private Button exitBtn;

    private final Runnable onPlay;

    public MenuView(Runnable onPlay) throws IOException {
        this.onPlay = onPlay;
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/menu.fxml"));
        fxmlLoader.setController(this);
        VBox root = fxmlLoader.load();
        this.getChildren().add(root);

    }

    @FXML
    private void initialize() {
        styleImageButton(this.exitBtn, "/assets/exitButtn.png");
        styleImageButton(this.playBtn, "/assets/playBttn.png");
        playBtn.setOnAction(e -> {
            onPlay.run();
        });
        exitBtn.setOnAction(e -> {
            Platform.exit();
        });
    }

    private void styleImageButton(Button btn, String imagePath) {
        Image img = new Image(Objects.requireNonNull(getClass().getResourceAsStream(imagePath)));
        ImageView imgView = new ImageView(img);
        imgView.setFitWidth(200);
        imgView.setFitHeight(80);
        imgView.setPreserveRatio(true);

        btn.setGraphic(imgView);
        btn.setText("");
        btn.setStyle("-fx-background-color: transparent; -fx-border-color: transparent; -fx-padding: 0;");
        btn.setOnMouseEntered(e -> imgView.setOpacity(0.8));
        btn.setOnMouseExited(e -> imgView.setOpacity(1.0));
        btn.setOnMousePressed(e -> imgView.setOpacity(0.6));
        btn.setOnMouseReleased(e -> imgView.setOpacity(1.0));
    }
}