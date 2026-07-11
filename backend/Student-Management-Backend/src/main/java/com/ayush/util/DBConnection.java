package com.ayush.util;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

public class DBConnection {
private static final String URL = "jdbc:mysql://localhost:3306/student_management";
private static final String UserName = "root";
private static final String passWord = "Ayush@00";

public static Connection getConnection() throws SQLException {
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
    } catch (ClassNotFoundException e) {
        e.printStackTrace();
    }

	return DriverManager.getConnection(URL,UserName,passWord);
}
}
