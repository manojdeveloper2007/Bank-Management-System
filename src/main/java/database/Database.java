package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    public static Connection databaseCon() throws SQLException {
        try {
            String url = System.getenv("SUPABASE_URL");
            String username = System.getenv("SUPABASE_USERNAME");
            String password = System.getenv("SUPABASE_DB_PASSWORD");
            return DriverManager.getConnection(url,username,password);
        }

        catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }
}
