package Views;

import Classes.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polyline;

import java.util.ArrayList;
import java.util.Objects;
import java.util.function.Consumer;

public class MapView extends Pane {

    private final Level level;

    private final ArrayList<EnemyView> enemiesOnScreen;
    private final ArrayList<ProjectileView> projectilesOnScreen;
    private final ArrayList<TurretView> turretsOnScreen;

    public final Polyline path;

    public MapView(Level level, Consumer<Slot> onSlotClick) {
        this.level = level;
        this.setPrefSize(800, 430);
        this.projectilesOnScreen = new ArrayList<>();
        this.turretsOnScreen = new ArrayList<>();
        this.enemiesOnScreen = new ArrayList<>();
        double[] doubleCoordinates = toDoubleArray(level.getWaypoints());
        this.path = new Polyline(doubleCoordinates);
        path.setStroke(Color.TRANSPARENT);
        this.getChildren().add(path);
        String backgroundPath = Objects.requireNonNull(getClass().getResource("/assets/fondo" + level.getLevelInt() + ".png")).toExternalForm();
        this.setStyle("-fx-background-image: url('" + backgroundPath + "'); -fx-background-size: cover;");
        this.setOnMouseClicked(e -> System.out.println(e.getX() + ", " + e.getY()));
        loadSlots(onSlotClick);
        PlayerBaseView pb = new PlayerBaseView(level.getWaypoints().getLast(), level.getLevelInt());
        this.getChildren().add(pb); // para que este arriba de todo, sino no se ve
    }

    private void loadSlots(Consumer<Slot> onSlotClick) {
        for (Slot s : this.level.getSlots()) {
            var sv = new SlotView(s);
            sv.setOnMouseClicked(e -> onSlotClick.accept(s));
            getChildren().add(sv);
        }
    }

    private double[] toDoubleArray(ArrayList<Coordinates> waypoints) {
        double[] res = new double[waypoints.size() * 2];
        for (int i = 0; i < waypoints.size(); i++) {
            res[i * 2] = waypoints.get(i).getX();
            res[i * 2 + 1] = waypoints.get(i).getY();
        }
        return res;
    }

    public void update() {

        handleEnemyUpdate();

        handleProjectileUpdate();

    }

    public void handleTurretUpdate(Slot slot) {
        turretsOnScreen.removeIf(tv -> {
            if (tv.getTurret() == slot.getTurret()) {
                getChildren().remove(tv);
                return true;
            }
            return false;
        });
        TurretView tv = new TurretView(slot.getTurret());
        SoundManager.playTurretPlacement();
        turretsOnScreen.add(tv);
        getChildren().add(tv);
    }

    private void handleEnemyUpdate() {
        //-> por cda enemigo q esta vivo, lo ponemos en pantalla (renderizamos)
        var activeEnemies = level.getActiveEnemies();
        for (Enemy _ : activeEnemies) {
            if (enemiesOnScreen.size() < level.getActiveEnemies().size()) {
                Enemy nuevo = level.getActiveEnemies().getLast();
                EnemyView ev = new EnemyView(nuevo);
                enemiesOnScreen.add(ev);
                SoundManager.playEnemySpawn();
                this.getChildren().add(ev);
            }
        }
        enemiesOnScreen.removeIf(ev -> {
            if (ev.getEnemy().isNotAlive()) {
                getChildren().remove(ev);
                if (!ev.getEnemy().hasReachedBase()) {
                    SoundManager.playEnemyDeath();
                }
                return true;
            }
            return false;
        });

        for (EnemyView ev : enemiesOnScreen) {
            ev.update();
        }
    }

    private void handleProjectileUpdate() {
        //-> idem con balas
        for (Slot s : level.getSlots()) { // por cada slot
            if (!s.isOccupied()) continue;
            for (Projectile p : s.getTurret().getProjectiles()) { // por cada projectil de la torreta en ESE slot
                boolean found = false;
                for (ProjectileView pv : projectilesOnScreen) { // me fijo entre los proyectiles en pantalla si ya lo renderice
                    if (pv.getProjectile() == p) {
                        found = true;
                        break;
                    }
                }
                if (!found) { // si no lo renderice lo hago
                    var pv = new ProjectileView(p);
                    projectilesOnScreen.add(pv);
                    getChildren().add(pv);
                }
            }
        }
        //actualizo todos
        projectilesOnScreen.removeIf(pv -> {
            if (pv.getProjectile().isNotActive()) {
                getChildren().remove(pv);
                return true;
            }
            return false;
        });
        for (ProjectileView pv : projectilesOnScreen) {
            pv.update();
        }
    }

}