import java.sql.Connection;
import java.sql.PreparedStatement;

public class TestInsert {

    public static void main(String[] args) {

        try {
            Connection con = DatabaseConnection.getConnection();

            String sql = "INSERT INTO leaderboard(player_name, attempts) VALUES (?, ?)";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, "TestPlayer");
            pst.setInt(2, 5);

            pst.executeUpdate();

            con.close();

            System.out.println("DATA INSERTED SUCCESSFULLY!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}