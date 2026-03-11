import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private final static String url="jdbc:postgresql://localhost:5432/HospitalManagement";
    private final static String UserName="postgres";
    private final static String password="   ";
    public static Connection getConnecton() throws SQLException {
        return DriverManager.getConnection(url,UserName,password);
    }

}

