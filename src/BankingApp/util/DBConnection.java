package BankingApp.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // REQUIRED
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bankdb",
                    "root",
                    "Joshishreya423" // change if needed
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
