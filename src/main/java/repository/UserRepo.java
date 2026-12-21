package repository;

import database.Database;
import model.users.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepo {
    static Connection con;
    static PreparedStatement st;

    static {
        try {
            con = Database.databaseCon();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static int createUser(User user) throws SQLException {
        String query = "insert into users(name,age,phoneNumber) values (?,?,?)";
        st = con.prepareStatement(query);
        st.setString(1,user.getName());
        st.setInt(2,user.getAge());
        st.setLong(3,user.getPhoneNumber());

        int row = st.executeUpdate();

        if (row <= 0) {
            System.out.println("Something wrong, data cannot be insert");
        }

        else{
            System.out.println(row + " affected");
            System.out.println("user created successfully");
            String query1 = "select id from users where phoneNumber = ?";
            st = con.prepareStatement(query1);
            st.setLong(1,user.getPhoneNumber());
            ResultSet id = st.executeQuery();
            if (id.next()) {
                return id.getInt("id");
            }

            else{
                return -1;
            }
        }
        return -1;
    }

    public static boolean checkLogin(int id , String name) throws SQLException {
        String query = "select exists (select 1 from users where id = ? and name = ?)";
        st = con.prepareStatement(query);
        st.setInt(1 , id);
        st.setString(2 , name);
        ResultSet rs = st.executeQuery();

        if (rs.next()) {
            boolean exist = rs.getBoolean(1);
            if (exist) {
                return true;
            }
        }
        return false;
    }

}
