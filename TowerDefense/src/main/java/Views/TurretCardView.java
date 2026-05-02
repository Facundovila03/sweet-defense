package Views;

import Classes.TurretType;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class TurretCardView extends VBox {

    private static final String BASE_STYLE =
            "-fx-background-color: rgba(211, 211, 211, 1);" +
                    "-fx-background-radius: 12;" +
                    "-fx-border-color: rgba(200,200,200,0.6);" +
                    "-fx-border-radius: 12;" +
                    "-fx-border-width: 1.5;" +
                    "-fx-padding: 10 14 10 14;" +
                    "-fx-cursor: hand;";

    private static final String HOVER_STYLE =
            "-fx-background-color: rgba(220, 180, 170, 0.85);" +
                    "-fx-background-radius: 12;" +
                    "-fx-border-color: rgba(220, 180, 170, 0.85);" +
                    "-fx-border-radius: 12;" +
                    "-fx-border-width: 1.5;" +
                    "-fx-padding: 10 14 10 14;" +
                    "-fx-cursor: hand;";

    private static final String SELECTED_STYLE =
            "-fx-background-color: rgba(200, 140, 130, 0.90);" +
                    "-fx-background-radius: 12;" +
                    "-fx-border-color: rgba(200, 140, 130, 0.90);" +
                    "-fx-border-radius: 12;" +
                    "-fx-border-width: 2;" +
                    "-fx-padding: 10 14 10 14;" +
                    "-fx-cursor: hand;";

    private boolean selected = false;
    private final TurretType turretType;

    public TurretCardView(TurretType type) {
        this.turretType = type;
        this.setAlignment(Pos.CENTER);
        this.setSpacing(6);
        this.setPrefSize(140, 130);
        this.setMaxSize(140, 130);
        this.setStyle(BASE_STYLE);

        Label nameLabel = new Label(formatName(type.name()));
        nameLabel.setStyle(
                "-fx-text-fill: #ffffff;" +
                        "-fx-font-size: 11px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-family: 'Courier New';"
        );

        ImageView imgView = new ImageView();
        imgView.setFitWidth(52);
        imgView.setFitHeight(52);
        imgView.setPreserveRatio(true);
        imgView.setSmooth(true);
        try {
            var stream = getClass().getResourceAsStream("/assets/raid" + type.getSprite() + ".png");
            if (stream != null) {
                imgView.setImage(new Image(stream));
            }
        } catch (Exception ignored) {}

        Label costLabel = new Label("$" + type.getCost());
        costLabel.setStyle(
                "-fx-text-fill: #ffffff;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-family: 'Courier New';"
        );

        this.getChildren().addAll(nameLabel, imgView, costLabel);

        DropShadow normalGlow   = new DropShadow(8,  Color.web("#c8845a", 0.0));
        DropShadow hoverGlow    = new DropShadow(18, Color.web("#c8845a", 0.5));
        DropShadow selectedGlow = new DropShadow(22, Color.web("#b4463c", 0.7));

        this.setEffect(normalGlow);

        this.setOnMouseEntered(e -> {
            if (!selected) {
                this.setStyle(HOVER_STYLE);
                this.setEffect(hoverGlow);
            }
        });

        this.setOnMouseExited(e -> {
            if (!selected) {
                this.setStyle(BASE_STYLE);
                this.setEffect(normalGlow);
            }
        });
    }

    public void setSelected(boolean sel) {
        this.selected = sel;
        if (sel) {
            this.setStyle(SELECTED_STYLE);
            this.setEffect(new DropShadow(22, Color.web("#b4463c", 0.7)));
        } else {
            this.setStyle(BASE_STYLE);
            this.setEffect(new DropShadow(8, Color.web("#c8845a", 0.0)));
        }
    }

    public TurretType getTurretType() {
        return turretType;
    }

    private String formatName(String raw) {
        return raw.charAt(0) + raw.substring(1).toLowerCase();
    }
}