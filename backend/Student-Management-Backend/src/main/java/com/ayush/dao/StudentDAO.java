package com.ayush.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.ayush.entity.Student;
import com.ayush.util.DBConnection;

public class StudentDAO {
public boolean addStudent(Student student) {
	String query = "INSERT INTO students (name,age,email,course,phone) VALUES (?,?,?,?,?)";
	try(
			Connection conn = DBConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(query);
			) {
		ps.setString(1, student.getName() );
		ps.setInt(2, student.getAge());
		ps.setString(3, student.getEmail());
		ps.setString(4, student.getCourse());
		ps.setString(5, student.getPhone());
		int rows = ps.executeUpdate();
		return rows > 0;
		
		
	}catch(SQLException e) {
		e.printStackTrace();
		return false;
	}
	
}
}
