package dbutil;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnectionTest {

    public static void main(String[] args) {
        Connection connection = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("드라이브 로드 true");
            DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "jdbcuser", "jdbcuser");
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("err");
        }
    }

}
