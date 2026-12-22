package repository;
import database.Database;
import model.transaction.Transaction;
import java.sql.*;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransactionRepo {

    static Connection con;
    static PreparedStatement st;

    static {
        try {
            con = Database.databaseCon();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static void transferMoney(Transaction obj) throws SQLException {

        try {
            con.setAutoCommit(false);
            String debit = "update account set initial_balance = initial_balance - ? where account_number = ? and initial_balance >= ?";
            String credit = "update account set initial_balance = initial_balance + ? where account_number = ?";

            st = con.prepareStatement(debit);

            st.setFloat(1,obj.getTransactionAmount());
            st.setLong(2,obj.getFromAccount());
            st.setFloat(3,obj.getTransactionAmount());

            int result = st.executeUpdate();

            if (result != 1) {
                throw new SQLException("Amount cannot be debit");
            }

            st = con.prepareStatement(credit);

            st.setFloat(1,obj.getTransactionAmount());
            st.setLong(2,obj.getToAccount());

            int result2 = st.executeUpdate();

            if (result2 != 1) {
                throw new SQLException("Amount cannot be recieved");
            }

            System.out.println("Money transfer successfully");

            String query1 = "select id from account where account_number = ?";

            st = con.prepareStatement(query1);
            st.setLong(1 , obj.getFromAccount());
            ResultSet rs1 = st.executeQuery();
            int user_id1 = 0;
            int user_id2 = 0;
            if (rs1.next()) {
                user_id1 = rs1.getInt(1);
            }

            st.setLong(1,obj.getToAccount());
            ResultSet rs2 = st.executeQuery();

            if (rs2.next()) {
                user_id2 = rs2.getInt(1);
            }

            if (user_id1 == 0 || user_id2 == 0) {
                System.out.println("User not found,something wrong in transaction history");
                throw new SQLException("");
            }
            String query2 = "insert into transaction(from_account,to_account,amount,transaction_type) values (?,?,?,?)";

            st = con.prepareStatement(query2);
            st.setInt(1,user_id1);
            st.setInt(2,user_id2);
            st.setFloat(3,obj.getTransactionAmount());
            st.setString(4,obj.getTransactionType());

            int ans = st.executeUpdate();
            if (ans != 1) {
                throw new SQLException("Transaction history not saved");
            }
            con.commit();
        }

        catch (SQLException e) {
//            rollback to previous amounts
            con.rollback();
            System.out.println("Transaction failed");
        }

    }

    public static void depositMoney(Transaction obj) throws SQLException {

        try {
            String query = "update account set initial_balance = initial_balance + ? where account_number = ?";
            st = con.prepareStatement(query);
            st.setFloat(1,obj.getTransactionAmount());
            st.setLong(2,obj.getToAccount());

            int row = st.executeUpdate();
            if (row != 1) {
                throw new SQLException();
            }

            System.out.println("Money debit successfully");
            String query2 = "select id from account where account_number = ?";
            st = con.prepareStatement(query2);
            st.setLong(1,obj.getToAccount());

            ResultSet rs = st.executeQuery();
            int id = 0;
            if (rs.next()) {
                id = rs.getInt(1);
            }
            String query3 = "insert into transaction(to_account,amount,transaction_type) values (?,?,?)";
            st = con.prepareStatement(query3);
            st.setInt(1,id);
            st.setFloat(2,obj.getTransactionAmount());
            st.setString(3,obj.getTransactionType());

            row = st.executeUpdate();
            if (row != 1) {
                System.out.println("error");
                throw new SQLException();
            }
        }

        catch (SQLException e) {
            System.out.println("Money failed to deposit");
        }

    }

    public static void withDraw(Transaction obj) {
        try {
            String query = "update account set initial_balance = initial_balance - ? where account_number = ? and initial_balance >= ?";
            st = con.prepareStatement(query);
            st.setFloat(1,obj.getTransactionAmount());
            st.setLong(2,obj.getToAccount());
            st.setFloat(3,obj.getTransactionAmount());

            int row = st.executeUpdate();
            if (row != 1) {
                throw new SQLException();
            }

            System.out.println("Money withdraw successfully");
            String query2 = "select id from account where account_number = ?";
            st = con.prepareStatement(query2);
            st.setLong(1,obj.getToAccount());

            ResultSet rs = st.executeQuery();
            int id = 0;
            if (rs.next()) {
                id = rs.getInt(1);
            }
            String query3 = "insert into transaction(to_account,amount,transaction_type) values (?,?,?)";
            st = con.prepareStatement(query3);
            st.setInt(1,id);
            st.setFloat(2,obj.getTransactionAmount());
            st.setString(3,obj.getTransactionType());

            row = st.executeUpdate();
            if (row != 1) {
                System.out.println("error");
                throw new SQLException();
            }
        }

        catch (SQLException e) {
            System.out.println("Money failed to deposit");
        }
    }

}
