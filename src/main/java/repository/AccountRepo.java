package repository;

import database.Database;
import model.account.Account;

import java.math.BigInteger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountRepo {
    static Connection con;
    static PreparedStatement st;

    static {
        try {
            con = Database.databaseCon();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static long accountCreate(Account acc, int id) throws SQLException {
        String query = "insert into account(user_id,type,initial_balance) values (?,?,?)";
        st = con.prepareStatement(query);
        st.setInt(1,id);
        st.setString(2,acc.getAccountType());
        st.setFloat(3,acc.getInitialBalance());

        int row = st.executeUpdate();

        if (row > 0) {
            System.out.println("Account created successfully");
            return getAccountNumber(id);
        }

        else {
            System.out.println("Something wrong to create account");
        }
        return -1;
    }

    public static long getAccountNumber(int userid) throws SQLException {
        String query = "select account_number from account where user_id = (?)";
        st = con.prepareStatement(query);
        st.setInt(1 , userid);
        ResultSet rs = st.executeQuery();

        if (rs.next()) {
            return rs.getLong("account_number");
        }

        return -1;
    }

    public static float getBalance(long accountNumber) throws SQLException {
        String query = "select initial_balance from account where account_number = ?";
        st = con.prepareStatement(query);
        st.setLong(1,accountNumber);
        ResultSet result = st.executeQuery();

        if (result.next()) {
            return result.getFloat(1);
        }
        return -1.0f;
    }
 }
