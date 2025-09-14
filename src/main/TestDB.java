package main;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestDB {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/qlsinhvien?useSSL=false&serverTimezone=Asia/Ho_Chi_Minh";
        String user = "root";
        String pass = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, pass);
            System.out.println("Kết nối thành công tới DB!");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
