package db;

import java.sql.*;

public class DBUtility {
    private static final String DATABASE_NAME = "db_connect_demo";
    private static final String CONNECTION_STRING = "jdbc:mysql://localhost:3306/"+DATABASE_NAME;
    private static final String USERNAME = "root";
    private static final String PASSWORD = "1234$";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            //Nạp lớp thư viện
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(CONNECTION_STRING,USERNAME,PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return conn;
    }

    public static void main(String[] args) {
        System.out.println(getConnection());
    }

    public static void closeAll(Connection conn, Statement stmt, ResultSet rs) {
        if(rs!=null){
            try {
                rs.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        if(stmt!=null){
            try {
                stmt.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        if(conn!=null){
            try {
                conn.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
