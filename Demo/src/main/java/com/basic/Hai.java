package com.basic;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;


@WebServlet("/Hai")
public class Hai extends GenericServlet {
	private static final long serialVersionUID = 1L;
       

	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		System.out.println("haii....");
		
		String a = request.getParameter("aval");
		
		int aval = Integer.parseInt(a);
		
		System.out.println(aval);
	}

}
