package segment5;

import java.sql.*;

public class SQLExceptionDemo {public static void main(String[] args) {
    Connection conn = null;
    Statement stmt=null;
    ResultSet rs=null;
    try {
        // 错误的数据库URL
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/wrong_db", "user", "password");
        stmt = conn.createStatement();
        rs = stmt.executeQuery("SELECT * FROM wrong_table");
    } catch (SQLException e) {
        e.printStackTrace();
    } finally {
        try {
            if(rs!=null){
                rs.close();
            }
            if(stmt!=null) {
                stmt.close();
            }
            if(conn!=null) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
}
