import java.awt.Point;
import java.util.Objects;

public class Circle extends Item {
  private Point center;
  private double radius;

  public Circle(Point center, double radius) {
    setCenter(center);
    setRadius(radius);
  }

  public void setCenter(Point center) {
    this.center = new Point(Objects.requireNonNull(center, "center"));
  }

  public void setRadius(double radius) {
    if (!Double.isFinite(radius) || radius < 0) {
      throw new IllegalArgumentException("Radius must be finite and nonnegative");
    }
    this.radius = radius;
  }

  @Override
  public boolean includes(Point point) {
    return point != null && Math.abs(distance(point, center) - radius) < 10.0;
  }

  @Override
  public void render(UIContext uiContext) {
    uiContext.drawCircle(new Point(center), radius);
  }

  @Override
  public void translate(int dx, int dy) {
    center.translate(dx, dy);
  }
}
