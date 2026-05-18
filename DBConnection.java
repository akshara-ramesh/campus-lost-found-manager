import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static final String URL = "jdbc:mysql://127.0.0.1:3307/lost_found_db";
    static final String USER = "root";
    static final String PASSWORD = System.getenv("DB_PASSWORD");

    public static Connection getConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database Connected Successfully");

            return conn;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}