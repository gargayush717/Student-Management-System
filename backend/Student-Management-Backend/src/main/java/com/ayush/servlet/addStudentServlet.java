package com.ayush.servlet;

import java.io.BufferedReader;
import java.io.IOException;

import com.ayush.dao.StudentDAO;
import com.ayush.entity.Student;
import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



@WebServlet("/students")
public class addStudentServlet extends HttpServlet{
	
	
@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException,IOException {
		BufferedReader reader = req.getReader();
		Gson gson = new Gson();
		Student student = gson.fromJson(reader, Student.class);
		StudentDAO studentDAO = new StudentDAO();
		boolean status = studentDAO.addStudent(student);
		res.setContentType("application/json");
		if(status) {
			res.setStatus(HttpServletResponse.SC_CREATED);
			res.getWriter().write("{\"message\":\"Student added successfully\"}");
		}else {
			res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			res.getWriter().write("{\"message\":\"failed to add student\"}");
		}
	}
}
