package com.demo;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class MyServlet extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
//		System.out.println("generic servlet called");
		PrintWriter out = res.getWriter();
		out.println("<h1 style = 'color:green'>welcome to generic servlet</h1>");
	}

}
