import java.awt.Point;

public class PolygonCommand extends Command {
    private Polygon polygon;

    public PolygonCommand(Point point) {
        polygon = new Polygon(point);
    }

    public void addVertex(Point point) {
        polygon.addVertex(point);
        model.setChanged();
    }

    @Override
    public void execute() {
        model.addItem(polygon);
    }

    @Override
    public boolean undo() {
        // Selected items are stored separately by Model
        model.unSelect(polygon);
        model.removeItem(polygon);
        return true;
    }

    @Override
    public boolean redo() {
        execute();
        return true;
    }
    
    @Override
    public boolean end() {
        polygon.close();
        return true;
    }
}
