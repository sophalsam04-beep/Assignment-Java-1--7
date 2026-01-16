/// Assignment : Lek 3

import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class GraphicPanel extends JPanel {

    public GraphicPanel() {
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.drawString("Hello Graphic !", 100, 100);
    }

    // MAIN METHOD (combined here)
    public static void main(String[] args) {
        JFrame frame = new JFrame("Lek 3");
        frame.add(new GraphicPanel());
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
