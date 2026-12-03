import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class PolygonButton extends JButton implements ActionListener {
    protected JPanel drawingPanel;
    protected View view;
    private MouseHandler mouseHandler;
    private PolygonCommand polygonCommand;
    private UndoManager undoManager;

    public PolygonButton(UndoManager undoManager, View jFrame, JPanel jPanel) {
        super("Polygon");
        this.undoManager = undoManager;
        addActionListener(this);
        view = jFrame;
        drawingPanel = jPanel;
        mouseHandler = new MouseHandler();
    }

    public void actionPerformed(ActionEvent event) {
        view.setCursor(new Cursor(Cursor.CROSSHAIR_CURSOR));
        mouseHandler.reset();
        drawingPanel.addMouseListener(mouseHandler);
    }

    private class MouseHandler extends MouseAdapter {
        private int pointCount = 0;
        public void reset() {
            pointCount = 0;
        }

        public void mouseClicked(MouseEvent event) {
            if (event.getButton() == MouseEvent.BUTTON1) { // left clikc
                if (++pointCount == 1) { // make first click 1 before compare
                    polygonCommand = new PolygonCommand(View.mapPoint(event.getPoint()));
                    undoManager.beginCommand(polygonCommand);
                } else {
                    polygonCommand.addVertex(View.mapPoint(event.getPoint()));
                }

            } else if (event.getButton() == MouseEvent.BUTTON3) { // right click
                drawingPanel.removeMouseListener(this);
                view.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                if (pointCount > 0) {
                    pointCount = 0;
                    undoManager.endCommand(polygonCommand);
                }
            }
        }
    }
}