import java.awt.FontMetrics;
import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class CenterTextPanel extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        String text = "Hello Graphic!";
        FontMetrics fm = g.getFontMetrics();

        int panelWidth = getWidth();
        int panelHeight = getHeight();

        int textWidth = fm.stringWidth(text);
        int textHeight = fm.getHeight();

        // Calculate centered position
        int x = (panelWidth - textWidth) / 2;
        int y = (panelHeight - textHeight) / 2 + fm.getAscent();

        g.drawString(text, x, y);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Centered Text");
        frame.add(new CenterTextPanel());
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
