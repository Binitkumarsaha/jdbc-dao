package util;
import java.sql.*;


public class DBConnection {
    private static final String URL =
            "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String USER =
            "c##scott";
    private static final String PASSWORD =
            "tiger";
    public static Connection getConnection()
            throws SQLException {
        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );
    }


}

