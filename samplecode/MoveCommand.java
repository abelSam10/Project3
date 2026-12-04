import java.util.*;
public class MoveCommand extends Command {
  private Vector itemList;
  private int dx;
  private int dy;
  public MoveCommand() {
    itemList = new Vector();
    Enumeration enumeration = model.getSelectedItems();
    while (enumeration.hasMoreElements()) {
      Item item = (Item)(enumeration.nextElement());
      itemList.add(item);
    }
  }
  public boolean hasSelectedItems() {
    return !itemList.isEmpty();
  }
  public void setDistance(int dx, int dy) {
    this.dx = dx;
    this.dy = dy;
  }
  public void execute() {
    Enumeration enumeration = itemList.elements();
    while (enumeration.hasMoreElements()) {
      ((Item) enumeration.nextElement()).translate(dx, dy);
    }
    model.setChanged();
  }
  public boolean undo() {
    Enumeration enumeration = itemList.elements();
    while (enumeration.hasMoreElements()) {
      ((Item) enumeration.nextElement()).translate(-dx, -dy);
    }
    model.setChanged();
    return true;
  }
  public boolean redo() {
    execute();
    return true;
  }
}
