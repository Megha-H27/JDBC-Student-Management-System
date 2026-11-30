
package crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.FileInputStream;

public class DBConnection {

    public static Connection getConnection() throws Exception {

        Properties p = new Properties();

        p.load(new FileInputStream("db.properties"));

        String username = p.getProperty("db.username");
        String password = p.getProperty("db.password");

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/StudentDB",
                username,
                password
        );

        return c;
    }
}
