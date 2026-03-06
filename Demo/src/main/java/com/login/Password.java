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


@WebServlet("/Password")
public class Password extends HttpServlet {
	private static final long serialVersionUID = 1L;
 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String password = request.getParameter("password");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/student?user=root&password=Manoj@20040429");
			
			PreparedStatement preparedStatement = connection.prepareStatement("select * from user where email=? and password=?");
			
			HttpSession session = request.getSession();
		    String email = (String) session.getAttribute("email");
			
			preparedStatement.setString(1, email);
			preparedStatement.setString(2, password);
			
			
			ResultSet resultSet = preparedStatement.executeQuery();
			
			
			
			if(resultSet.next()) {
				RequestDispatcher dispatcher = request.getRequestDispatcher("LandingPage.html");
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
