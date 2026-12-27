import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/webproject"
      + "?useUnicode=true&characterEncoding=utf8"
      + "&connectionCollation=utf8mb4_unicode_ci"
      + "&serverTimezone=UTC";
    //The extended URL adds unicode support and assists in timezone implementation =)

    //The MySQL login is read from environment variables, so it stays out of the code
    private static final String USER_VARIABLE = "AUSSOCIAL_DB_USER";
    private static final String PASSWORD_VARIABLE = "AUSSOCIAL_DB_PASSWORD";

    public static Connection getConnection() throws SQLException {
    	return DriverManager.
    	getConnection(
    	URL,
    	readVariable(USER_VARIABLE),
    	readVariable(PASSWORD_VARIABLE));
    	}
    
    private static String readVariable(String name) throws SQLException {
    	String value = System.getenv(name);
    	if (value == null) {
    		throw new SQLException("The environment variable " + name + " is not set. See \"Running the app\" in README.md.");
    	}
    	return value;
    	}
}