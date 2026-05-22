import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Random;

public class GameWindow extends JFrame {

    private int randomNumber;
    private int attempts = 0;

    public GameWindow() {

        randomNumber = new Random().nextInt(100) + 1;

        setTitle("Game Window");
        setSize(400, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 🧱 NEON BORDER + DARK BACKGROUND
        getRootPane().setBorder(BorderFactory.createLineBorder(new Color(0, 140, 255), 3));
        getContentPane().setBackground(new Color(10, 12, 25));

        setLayout(new BorderLayout());

        // ✨ HEADER
        JLabel title = new JLabel("GUESS A NUMBER (1-100)", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        add(title, BorderLayout.NORTH);

        // 📦 MAIN PANEL
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(10, 12, 25));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 35, 15, 35)); // 🔥 MORE TOP SPACE

        JLabel nameLabel = new JLabel("Player Name:");
        JLabel guessLabel = new JLabel("Your Guess:");

        nameLabel.setForeground(Color.WHITE);
        guessLabel.setForeground(Color.WHITE);

        JTextField nameField = new JTextField();
        JTextField guessField = new JTextField();

        styleField(nameField);
        styleField(guessField);

        // 🧱 ROW 1
        JPanel row1 = new JPanel(new BorderLayout());
        row1.setBackground(new Color(10, 12, 25));
        row1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));

        row1.add(nameLabel, BorderLayout.WEST);
        row1.add(nameField, BorderLayout.CENTER);

        // 🧱 ROW 2
        JPanel row2 = new JPanel(new BorderLayout());
        row2.setBackground(new Color(10, 12, 25));
        row2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));

        row2.add(guessLabel, BorderLayout.WEST);
        row2.add(guessField, BorderLayout.CENTER);

        // BUTTONS
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(10, 12, 25));
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));

        JButton guessButton = new JButton("Guess");
        JButton backButton = new JButton("Back");

        styleButton(guessButton);
        styleButton(backButton);

        buttonPanel.add(guessButton);
        buttonPanel.add(backButton);

        // MESSAGE
        JLabel messageLabel = new JLabel("Attempts: 0", SwingConstants.CENTER);
        messageLabel.setForeground(Color.LIGHT_GRAY);

        // ADD UI
        panel.add(row1);
        panel.add(Box.createVerticalStrut(12)); // 🔥 SMALL GAP
        panel.add(row2);
        panel.add(Box.createVerticalStrut(18)); // 🔥 MORE BALANCE
        panel.add(buttonPanel);

        add(panel, BorderLayout.CENTER);
        add(messageLabel, BorderLayout.SOUTH);

        // 🎮 GAME LOGIC
        guessButton.addActionListener(e -> {

            try {
                int guess = Integer.parseInt(guessField.getText());
                attempts++;

                if (guess < randomNumber) {
                    messageLabel.setText("Attempts: " + attempts + " | Too Low");
                }
                else if (guess > randomNumber) {
                    messageLabel.setText("Attempts: " + attempts + " | Too High");
                }
                else {
                    messageLabel.setText("Attempts: " + attempts + " | Correct!");

                    saveScore(nameField.getText(), attempts);

                    JOptionPane.showMessageDialog(
                            this,
                            "🎉 YOU GUESSED IT RIGHT!\nAttempts: " + attempts,
                            "Victory",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid number!");
            }
        });

        backButton.addActionListener(e -> {
            dispose();
            new MainMenu();
        });

        setVisible(true);
    }

    // 🎨 FIELD STYLE
    private void styleField(JTextField field) {

        field.setPreferredSize(new Dimension(150, 25));
        field.setMaximumSize(new Dimension(150, 25));
        field.setMinimumSize(new Dimension(150, 25));

        field.setBackground(new Color(25, 28, 45));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 6));
    }

    // 🔘 BUTTON STYLE
    private void styleButton(JButton btn) {
        btn.setPreferredSize(new Dimension(100, 32));
        btn.setBackground(new Color(40, 60, 120));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
    }

    // 💾 SAVE SCORE
    private void saveScore(String playerName, int attempts) {

        try {
            Connection con = DatabaseConnection.getConnection();

            String sql = "INSERT INTO leaderboard(player_name, attempts) VALUES (?, ?)";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, playerName);
            pst.setInt(2, attempts);

            pst.executeUpdate();

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}