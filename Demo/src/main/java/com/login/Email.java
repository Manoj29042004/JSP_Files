package com.login;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/Email")
public class Email extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String email = request.getParameter("email");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/student?user=root&password=Manoj@20040429");
			
			PreparedStatement preparedStatement = connection.prepareStatement("select * from user where email=?");
			
			preparedStatement.setString(1, email);
			
			
			ResultSet resultSet = preparedStatement.executeQuery();
			
			HttpSession session = request.getSession();
		    session.setAttribute("email", email);
			
			if(resultSet.next()) {
				RequestDispatcher dispatcher = request.getRequestDispatcher("password.html");
				dispatcher.include(request, response);
			}
			else {
				RequestDispatcher dispatcher = request.getRequestDispatcher("email.html");
				dispatcher.include(request, response);
			}
			
			
			
			resultSet.close();
			preparedStatement.close();
			connection.close();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		
		
		
		
	}

}
