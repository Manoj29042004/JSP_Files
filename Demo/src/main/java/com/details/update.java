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
import java.sql.ResultSet;


@WebServlet("/update")
public class update extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub

        response.setContentType("text/html");
        PrintWriter writer = response.getWriter();

//        int id = Integer.parseInt(request.getParameter("id"));
//        String name = request.getParameter("name");
        
        try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/student?user=root&password=Manoj@20040429");
			
			//PreparedStatement preparedStatement = connection.prepareStatement("update student set name=? where sid=?");
			PreparedStatement preparedStatement = connection.prepareStatement("select * from student");

//			preparedStatement.setInt(2, id);
//			preparedStatement.setString(1, name);
			
			ResultSet resultSet = preparedStatement.executeQuery();
			
			
			//int row = preparedStatement.executeUpdate();
			
//			if (row>0) writer.println(" <h1 style=\"color: green;\">+Student name updated successful+</h1>");
//			else writer.println(" <h1 style=\"color: red;\">+No record found+</h1>");
			
			writer.println(" <table>\r\n"
				    + "\r\n"
				    + "  <tr>\r\n"
				    + "    <td>sid</td>\r\n"
				    + "    <td>name</td>\r\n"
				    + "    <td>initial</td>\r\n"
				    + "    <td>fname</td>\r\n"
				    + "    <td>mname</td>\r\n"
				    + "    <td>age</td>\r\n"
				    + "    <td>email</td>\r\n"
				    + "    <td>gender</td>\r\n"
				    + "    <td>qualifiactaion</td>\r\n"
				    + "    <td>address</td>\r\n"
				    + "  </tr>\r\n");

				while(resultSet.next()) {
				    writer.println("  <tr>\r\n"
				        + "    <td>" + resultSet.getString("sid") + "</td>\r\n"
				        + "    <td>" + resultSet.getString("name") + "</td>\r\n"
				        + "    <td>" + resultSet.getString("initial") + "</td>\r\n"
				        + "    <td>" + resultSet.getString("fname") + "</td>\r\n"
				        + "    <td>" + resultSet.getString("mname") + "</td>\r\n"
				        + "    <td>" + resultSet.getString("age") + "</td>\r\n"
				        + "    <td>" + resultSet.getString("email") + "</td>\r\n"
				        + "    <td>" + resultSet.getString("gender") + "</td>\r\n"
				        + "    <td>" + resultSet.getString("qualifiactaion") + "</td>\r\n"
				        + "    <td>" + resultSet.getString("address") + "</td>\r\n"
				        + "  </tr>\r\n");
				}
				writer.println("</table>");
			
			
			resultSet.close();
			preparedStatement.close();
			connection.close();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}

}
