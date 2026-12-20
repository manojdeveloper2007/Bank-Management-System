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
            Connection con = DriverManager.getConnection(url,username,password);

            System.out.println("Database connection established");

            return con;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
}
