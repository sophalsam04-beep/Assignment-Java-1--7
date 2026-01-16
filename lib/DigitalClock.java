import java.awt.Font;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

public class DigitalClock extends JFrame {

    private JLabel timeLabel;

    public DigitalClock() {
        setTitle("Digital Clock");

        timeLabel = new JLabel();
        timeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 40));

        add(timeLabel);

        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Update time every second
        Timer timer = new Timer(1000, e -> updateTime());
        timer.start();

        updateTime(); // show immediately
    }

    private void updateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("h:mm:ss a");
        timeLabel.setText(sdf.format(new Date()));
    }

    public static void main(String[] args) {
        new DigitalClock().setVisible(true);
    }
}
