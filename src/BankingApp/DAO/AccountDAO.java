package BankingApp.DAO;

import BankingApp.model.UserAccount;
import BankingApp.util.DBConnection;
import BankingApp.util.FileLogger;

import java.sql.*;

public class AccountDAO {

    public void createAccount(UserAccount acc) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO accounts VALUES (?,?,?)")) {

            ps.setInt(1, acc.getAccNo());
            ps.setString(2, acc.getName());
            ps.setDouble(3, acc.getBalance());
            ps.executeUpdate();

            FileLogger.log("Account Created: " + acc.getAccNo());
            System.out.println("Account Created Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public UserAccount getAccount(int accNo) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement("SELECT * FROM accounts WHERE acc_no=?")) {

            ps.setInt(1, accNo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new UserAccount(
                        rs.getInt("acc_no"),
                        rs.getString("name"),
                        rs.getDouble("balance"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void updateBalance(UserAccount acc) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(
                             "UPDATE accounts SET balance=? WHERE acc_no=?")) {

            ps.setDouble(1, acc.getBalance());
            ps.setInt(2, acc.getAccNo());
            ps.executeUpdate();

            FileLogger.log("Balance Updated: " + acc.getAccNo());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
