package com.calculator;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/calculator")
public class calculator extends GenericServlet {
	private static final long serialVersionUID = 1L;

	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		try {
			String a = request.getParameter("aval");
			String b = request.getParameter("bval");
			String c = request.getParameter("operation");
			
			int aval = Integer.parseInt(a);
			int bval = Integer.parseInt(b);
			
			int result = switch (c) {
				case "+" -> aval + bval;
				case "-" -> aval - bval;
				case "*" -> aval * bval;
				case "/" -> aval / bval;
				case "%" -> aval % bval;
				default -> throw new IllegalArgumentException("Unexpected operator: " + c);
			};

			out.printf("%d %s %d = %d", aval, c, bval, result);
			
		} catch (ArithmeticException e) {
			System.out.println("Error: Division by zero is not allowed.");
		} 
	}
}
