package Views;

import Classes.Coordinates;
import Classes.Slot;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class SlotView extends Rectangle {

    private final Slot slot;

    public SlotView(Slot slot) {
        super(50, 50);
        this.slot = slot;
        Coordinates position = slot.getPosition();
        this.setY(position.getY());
        this.setX(position.getX());
//        esto lo ponemos cuando tengamos el sprite del slot
//        Image img = new Image(getClass().getResourceAsStream("ruta/a/la/imagen"));
//        r.setFill(new ImagePattern(img));
        this.setFill(Color.AQUAMARINE);
        this.setOpacity(0.5);
    }

    public Slot getSlot() {
        return slot;
    }
}