package com.details;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@WebServlet("/Details")
public class Details extends GenericServlet {
    private static final long serialVersionUID = 1L;

    public void service(ServletRequest request, ServletResponse response) 
            throws ServletException, IOException {

        System.out.println("ok");

        response.setContentType("text/html");
        PrintWriter writer = response.getWriter();

        // Getting form parameters
        String name = request.getParameter("name");
        String initial = request.getParameter("initial");
        String fname = request.getParameter("fname");
        String mname = request.getParameter("mname");
        int age = Integer.parseInt(request.getParameter("age"));
        String email = request.getParameter("email");
        String gender = request.getParameter("gender");
        String qualification = request.getParameter("qualification");
        String address = request.getParameter("address");
        
        try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/student?user=root&password=Manoj@20040429");
			
			PreparedStatement preparedStatement = connection.prepareStatement("insert into student values(?,?,?,?,?,?,?,?,?,?)");
			
			preparedStatement.setInt(1, 1);
			preparedStatement.setString(2, name);
			preparedStatement.setString(3, initial);
			preparedStatement.setString(4, fname);
			preparedStatement.setString(5, mname);
			preparedStatement.setInt(6, age);
			preparedStatement.setString(7, email);
			preparedStatement.setString(8, gender);
			preparedStatement.setString(9, qualification);
			preparedStatement.setString(10, address);
			
			int row = preparedStatement.executeUpdate();
			
			if (row>0) writer.println(" <h1 style=\"color: red;\">+registration successful+</h1>");
			else writer.println(" <h1 style=\"color: red;\">+Unsucessfull+</h1>");
			
			preparedStatement.close();
			connection.close();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
        
       

        // Printing output
//        writer.println("<h1 style='color:red;'>" + initial + "</h1>");
//        writer.println("<h1 style='color:red;'>" + name + "</h1>");
//        writer.println("<h1 style='color:red;'>" + fname + "</h1>");
//        writer.println("<h1 style='color:red;'>" + mname + "</h1>");
//        writer.println("<h1 style='color:red;'>" + age + "</h1>");
//        writer.println("<h1 style='color:red;'>" + email + "</h1>");
//        writer.println("<h1 style='color:red;'>" + gender + "</h1>");
//        writer.println("<h1 style='color:red;'>" + qualification + "</h1>");
//        writer.println("<h1 style='color:red;'>" + address + "</h1>");
    }
}