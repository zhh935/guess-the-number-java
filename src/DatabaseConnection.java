import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/guess_game",
                    "zhastin",
                    "1111"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}