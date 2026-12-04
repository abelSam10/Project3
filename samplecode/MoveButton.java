import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class MoveButton extends JButton implements ActionListener {
  protected JPanel drawingPanel;
  protected View view;
  private MouseHandler mouseHandler;
  private MoveCommand moveCommand;
  private UndoManager undoManager;
  public MoveButton(UndoManager undoManager, View jFrame, JPanel jPanel) {
    super("Move");
    this.undoManager = undoManager;
    addActionListener(this);
    view = jFrame;
    drawingPanel = jPanel;
    mouseHandler = new MouseHandler();
  }
  public void actionPerformed(ActionEvent event) {
    moveCommand = new MoveCommand();
    if (!moveCommand.hasSelectedItems()) {
      return;
    }
    view.setCursor(new Cursor(Cursor.MOVE_CURSOR));
    drawingPanel.addMouseListener(mouseHandler);
  }
  private class MouseHandler extends MouseAdapter {
    private Point pressPoint;
    public void mousePressed(MouseEvent event) {
      pressPoint = View.mapPoint(event.getPoint());
    }
    public void mouseReleased(MouseEvent event) {
      Point releasePoint = View.mapPoint(event.getPoint());
      moveCommand.setDistance(releasePoint.x - pressPoint.x, releasePoint.y - pressPoint.y);
      undoManager.beginCommand(moveCommand);
      drawingPanel.removeMouseListener(this);
      view.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
      undoManager.endCommand(moveCommand);
    }
  }
}
