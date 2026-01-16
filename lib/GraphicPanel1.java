// Assignment : Lek 4
// Name : SAM SOPHAL


import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JPanel;


public class GraphicPanel1 extends JPanel {
   @Override
   protected void paintComponent(Graphics g) {
       super.paintComponent(g);


       // Draw rectangle with 10 pixel gap from borders
       int gap = 10;
       int rectWidth = getWidth() - 2 * gap;
       int rectHeight = getHeight() - 2 * gap;
       g.setColor(Color.BLACK);
       g.drawRect(gap, gap, rectWidth, rectHeight);


       // Draw pink string halfway vertically
       String text = "Hello Graphics !";
       g.setColor(Color.PINK);
       FontMetrics fm = g.getFontMetrics();
       int textWidth = fm.stringWidth(text);
       int x = (getWidth() - textWidth) / 2;
       int y = getHeight() / 2 + fm.getAscent() / 2;
       g.drawString(text, x, y);
   }


   public static void main(String[] args) {
       JFrame frame = new JFrame("Graphic Panel");
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       frame.setSize(400, 300);
       frame.add(new GraphicPanel());
       frame.setVisible(true);
   }
}

