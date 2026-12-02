import java.awt.Point;
import java.util.Objects;

public class CircleCommand extends Command {
  private final Point point1;
  private final Circle circle;

  public CircleCommand(Point point1) {
    this.point1 = new Point(Objects.requireNonNull(point1, "point1"));
    circle = new Circle(this.point1, 0.0);
  }

  public void setSecondPoint(Point point2) {
    Objects.requireNonNull(point2, "point2");
    int x = (int) Math.round((point1.getX() + point2.getX()) / 2.0);
    int y = (int) Math.round((point1.getY() + point2.getY()) / 2.0);
    circle.setCenter(new Point(x, y));
    circle.setRadius(point1.distance(point2) / 2.0);
    model.setChanged();
  }

  @Override
  public void execute() {
    model.addItem(circle);
  }

  @Override
  public boolean undo() {
    // Selected items are stored separately by Model.
    model.unSelect(circle);
    model.removeItem(circle);
    return true;
  }

  @Override
  public boolean redo() {
    execute();
    return true;
  }

  @Override
  public boolean end() {
    return true;
  }
}
