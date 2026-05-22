import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {

    public MainMenu() {

        setTitle("Guess The Number");
        setSize(420, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        StarFieldPanel bg = new StarFieldPanel();
        bg.setLayout(new GridBagLayout());
        setContentPane(bg);

        JLabel title = new JLabel("GUESS THE NUMBER");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        // 🔵 SMALL START BUTTON
        JButton startButton = createPillButton("START GAME", new Color(0, 140, 255));

        JButton leaderboardButton = createSmallButton("Leaderboard");
        JButton exitButton = createSmallButton("Exit");

        // 🧱 CENTER PANEL (FIXED: NO GRIDLAYOUT STRETCH)
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        center.add(Box.createVerticalStrut(20));
        center.add(title);
        center.add(Box.createVerticalStrut(25));
        center.add(startButton);
        center.add(Box.createVerticalStrut(25));

        // bottom buttons
        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);
        bottomPanel.setLayout(new GridLayout(2, 1, 8, 8));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(15, 110, 10, 110));

        bottomPanel.add(leaderboardButton);
        bottomPanel.add(exitButton);

        center.add(bottomPanel);

        bg.add(center);

        // actions
        startButton.addActionListener(e -> {
            dispose();
            new GameWindow();
        });

        leaderboardButton.addActionListener(e -> {
            dispose();
            new LeaderboardWindow();
        });

        exitButton.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    // 🔵 SMALLER OBLONG BUTTON (REAL FIX)
    private JButton createPillButton(String text, Color color) {

        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (getModel().isRollover()) {
                    g2.setColor(color.brighter());
                } else {
                    g2.setColor(color);
                }

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
                super.paintComponent(g);
            }
        };

        btn.setPreferredSize(new Dimension(140, 32)); // 🔥 SMALLER NOW
        btn.setMaximumSize(new Dimension(140, 32));   // 🔥 IMPORTANT FIX
        btn.setMinimumSize(new Dimension(140, 32));

        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 12));

        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(false);

        return btn;
    }

    // small buttons with hover
    private JButton createSmallButton(String text) {

        JButton btn = new JButton(text);
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(30, 40, 70));
        btn.setFocusPainted(false);

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(new Color(60, 90, 160));
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(new Color(30, 40, 70));
            }
        });

        return btn;
    }
}