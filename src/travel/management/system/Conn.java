package travel.management.system;
// Java Database Connectivity (JDBC) - 5 Steps:
// 1. Register the JDBC driver (MySQL).
// 2. Create a connection to the database.
// 3. Create a statement object to send SQL queries.
// 4. Execute SQL queries (SELECT, INSERT, UPDATE, DELETE).
// 5. Process the results (if any) and close the connection.
 

import java.sql.*;

public class Conn {
    Connection c;
    Statement s;

    Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/travelmanagementsystem",
                "root",
                "MohanlalAary"
            );
            s = c.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

