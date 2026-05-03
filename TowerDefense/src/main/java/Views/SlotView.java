package Views;

import Classes.Coordinates;
import Classes.Slot;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

import java.util.Objects;

public class SlotView extends Rectangle {

    private final Slot slot;

    public SlotView(Slot slot) {
        super(70, 70);
        this.slot = slot;
        Coordinates position = slot.getPosition();
        this.setY(position.getY() - getHeight() / 2);
        this.setX(position.getX() - getWidth() / 2);
        Image img = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/assets/slot.png")));
        this.setFill(new ImagePattern(img));
//        this.setOpacity(0.5);
    }

    public Slot getSlot() {
        return slot;
    }
}