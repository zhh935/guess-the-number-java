import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {

    public static void main(String[] args) {

        try {
            String url = "jdbc:mysql://localhost:3306/guess_game";
            String user = "zhastin";
            String password = "1111"; //

            Connection con = DriverManager.getConnection(url, user, password);

            if (con != null) {
                System.out.println("CONNECTED SUCCESSFULLY TO MYSQL!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("CONNECTION FAILED!");
            e.printStackTrace();
        }
    }
}