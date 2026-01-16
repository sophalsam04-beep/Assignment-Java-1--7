// Assignment : Lek 2


import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;


public class LayoutManagerReview extends JFrame{
   JLabel name = new JLabel("Name:");
   JTextField tfName = new JTextField(20);
   JButton ok = new JButton("OK");




   public LayoutManagerReview(){
       setLayout(new FlowLayout());
       add(name);
       add(tfName);
       add(ok);
      
       setSize(300,150);
       setLocationRelativeTo(ok);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setVisible(true);
      
   }




   public static void main(String[] args) {
       new LayoutManagerReview();
   }




  
}



