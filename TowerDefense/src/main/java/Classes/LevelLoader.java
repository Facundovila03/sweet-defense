package Classes;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.IOException;
import java.util.ArrayList;

public class LevelLoader {

    public static Level load(String filename) throws IOException, SAXException, ParserConfigurationException {

        // abrir archivo
        var inputValidation = Level.class.getResourceAsStream("/" + filename);
        var inputParser = Level.class.getResourceAsStream("/" + filename);
        if (inputParser == null) throw new IOException("No se encontró el archivo: " + filename);

        SchemaFactory schemaFactory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
        Schema schema = schemaFactory.newSchema(LevelLoader.class.getResource("/level.xsd"));
        Validator validator = schema.newValidator();
        validator.validate(new StreamSource(inputValidation));

        //parseo el xml con DOM
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        var doc = builder.parse(inputParser);
        doc.getDocumentElement().normalize();
        Element root = doc.getDocumentElement();

        int money = Integer.parseInt(root.getAttribute("money"));
        int lvlInt = Integer.parseInt(root.getAttribute("id"));


        // Lista de waypoints
        var waypoints = availableWaypoints(doc);

        // Lista de enemigos
        var enemies = availableEnemies(doc);

        // Lista de slots disponibles
        var slots = availableSlots(doc);

        PlayerBase base = new PlayerBase(10);
        return new Level(waypoints, enemies, slots, base, lvlInt, money);
    }

    private static ArrayList<Coordinates> availableWaypoints(Document doc) {
        var waypoints = new ArrayList<Coordinates>();
        NodeList waypointNodes = doc.getElementsByTagName("waypoint");
        for (int i = 0; i < waypointNodes.getLength(); i++) {
            Element e = (Element) waypointNodes.item(i);
            double x = Double.parseDouble(e.getAttribute("x"));
            double y = Double.parseDouble(e.getAttribute("y"));
            waypoints.add(new Coordinates(x, y));
        }
        return waypoints;
    }

    private static ArrayList<Enemy> availableEnemies(Document doc) {
        var enemies = new ArrayList<Enemy>();
        NodeList enemiesNodes = doc.getElementsByTagName("enemy");
        for (int i = 0; i < enemiesNodes.getLength(); i++) {
            Element e = (Element) enemiesNodes.item(i);
            EnemyType type = EnemyType.valueOf(e.getAttribute("type"));
            double delay = Double.parseDouble(e.getAttribute("delay"));
            enemies.add(new Enemy(type, delay));
        }
        return enemies;
    }

    private static ArrayList<Slot> availableSlots(Document doc) {
        var slots = new ArrayList<Slot>();
        NodeList slotsNodes = doc.getElementsByTagName("slot");
        for (int i = 0; i < slotsNodes.getLength(); i++) {
            Element e = (Element) slotsNodes.item(i);
            double posX = Double.parseDouble(e.getAttribute("x"));
            double posY = Double.parseDouble(e.getAttribute("y"));
            var coordinate = new Coordinates(posX, posY);
            slots.add(new Slot(coordinate));
        }
        return slots;
    }
}