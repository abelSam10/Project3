import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class CircleButton extends JButton implements ActionListener {
  protected JPanel drawingPanel;
  protected View view;
  private MouseHandler mouseHandler;
  private CircleCommand circleCommand;
  private UndoManager undoManager;
  public CircleButton(UndoManager undoManager, View jFrame, JPanel jPanel) {
    super("Circle");
    this.undoManager = undoManager;
    addActionListener(this);
    view = jFrame;
    drawingPanel = jPanel;
    mouseHandler = new MouseHandler();
  }
  public void actionPerformed(ActionEvent event) {
    view.setCursor(new Cursor(Cursor.CROSSHAIR_CURSOR));
    mouseHandler.reset();
    // listen for clicks (diameter ends) and moves (live preview)
    drawingPanel.addMouseListener(mouseHandler);
    drawingPanel.addMouseMotionListener(mouseHandler);
  }
  private class MouseHandler extends MouseAdapter {
    private int pointCount = 0;
    public void reset() {
      pointCount = 0;
    }
    public void mouseClicked(MouseEvent event) {
      if (++pointCount == 1) {
        circleCommand = new CircleCommand(View.mapPoint(event.getPoint()));
        undoManager.beginCommand(circleCommand);
      } else if (pointCount == 2) {
        pointCount = 0;
        circleCommand.setSecondPoint(View.mapPoint(event.getPoint()));
        drawingPanel.removeMouseListener(this);
        drawingPanel.removeMouseMotionListener(this);
        view.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
        undoManager.endCommand(circleCommand);
      }
    }
    public void mouseMoved(MouseEvent event) {
      // live preview: only between the first and second click
      if (pointCount == 1) {
        circleCommand.setSecondPoint(View.mapPoint(event.getPoint()));
      }
    }
  }
}
