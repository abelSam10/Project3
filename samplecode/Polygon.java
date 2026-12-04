import java.awt.Point;
import java.util.*;

public class Polygon extends Item {
    private Vector vertices;
    private boolean closed;

    public Polygon(Point firstVertex) {
        vertices = new Vector();
        vertices.add(new Point(firstVertex));
        closed = false;
    }

    public void addVertex(Point point) {
        vertices.add(new Point(point));
    }

    public void close() {
        closed = true;
    }

    @Override
    public boolean includes(Point point) {
        Enumeration enumeration = vertices.elements();
        while (enumeration.hasMoreElements()) {
            if (distance(point, (Point) enumeration.nextElement()) < 10.0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void render(UIContext uiContext) {
        // The first vertex is drawn as a point, then it is line per vertex
        Point previous = (Point) vertices.firstElement();
        Enumeration enumeration = vertices.elements();
        while (enumeration.hasMoreElements()) {
            Point current = (Point) enumeration.nextElement();
            uiContext.drawLine(previous, current);
            previous = current;
        }
        
        if (closed) {
            uiContext.drawLine(previous, (Point) vertices.firstElement());
        }
    }

    @Override
    public void translate(int dx, int dy) {
        Enumeration enumeration = vertices.elements();
        while (enumeration.hasMoreElements()) {
            ((Point) enumeration.nextElement()).translate(dx, dy);
        }
    }
}
