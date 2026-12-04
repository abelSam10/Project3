import java.awt.*;
import java.util.*;
public class SelectCommand extends Command {
  private Item item;
  private boolean unselecting = false;
  public SelectCommand() {
  }
  public boolean setPoint(Point point) {
	boolean found = false;
    Enumeration enumeration = model.getItems();
    while (enumeration.hasMoreElements()) {
      item = (Item)(enumeration.nextElement());
      if (item.includes(point)) {
        model.markSelected(item);
		found = true;
        break;
      }
    }
    // no unselected item here, so check for a selected item to unselect
    enumeration = model.getSelectedItems();
    while (!found && enumeration.hasMoreElements()) {
      item = (Item)(enumeration.nextElement());
      if (item.includes(point)) {
        unselecting = true;
        model.unSelect(item);
        found = true;
      }
    }
	return found;
  }
  public boolean undo() {
    if (unselecting) {
      model.markSelected(item);
    } else {
      model.unSelect(item);
    }
    return true;
  }
  public boolean  redo() {
    execute();
    return true;
  }
  public void execute() {
    if (unselecting) {
      model.unSelect(item);
    } else {
      model.markSelected(item);
    }
  }
}
