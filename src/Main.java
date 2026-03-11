import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        Connection connection=DBConnection.getConnecton();
        DatabaseInitializer.createTables();
        if(connection!=null){
            System.out.println("connected");
        }
        else {
            System.out.println("not");
        }


    }
}