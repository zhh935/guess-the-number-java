import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class StarFieldPanel extends JPanel {

    private int[] x = new int[100];
    private int[] y = new int[100];
    private int[] speed = new int[100];

    public StarFieldPanel() {
        Random r = new Random();

        for (int i = 0; i < 100; i++) {
            x[i] = r.nextInt(400);
            y[i] = r.nextInt(350);
            speed[i] = 1 + r.nextInt(3);
        }

        Timer timer = new Timer(50, e -> {
            for (int i = 0; i < 100; i++) {
                y[i] += speed[i];

                if (y[i] > 350) {
                    y[i] = 0;
                    x[i] = r.nextInt(400);
                }
            }
            repaint();
        });

        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        setBackground(new Color(10, 12, 25)); // deep space

        g.setColor(Color.WHITE);

        for (int i = 0; i < 100; i++) {
            g.fillOval(x[i], y[i], 2, 2);
        }
    }
}