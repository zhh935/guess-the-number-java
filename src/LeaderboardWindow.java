import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class LeaderboardWindow extends JFrame {

    public LeaderboardWindow() {

        setTitle("Leaderboard");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // TITLE
        JLabel title = new JLabel("LEADERBOARD", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        // TABLE MODEL (FIX #1)
        String[] columns = {"Player Name", "Attempts"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);

        // LOAD DATA (FIX #2)
        loadLeaderboard(model);

        // BACK BUTTON
        JButton backButton = new JButton("Back");
        backButton.setBackground(new Color(100, 100, 100));
        backButton.setForeground(Color.WHITE);

        backButton.addActionListener(e -> {
            dispose();
            new MainMenu();
        });

        add(title, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(backButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    // DATABASE LOADER
    private void loadLeaderboard(DefaultTableModel model) {

        try {
            Connection con = DatabaseConnection.getConnection();

            String sql = "SELECT player_name, attempts FROM leaderboard ORDER BY attempts ASC";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                String player = rs.getString("player_name");
                int attempts = rs.getInt("attempts");

                model.addRow(new Object[]{player, attempts});
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}