package com.demo.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.beans.User;
import com.demo.service.LoginService;
import com.demo.service.LoginServiceImpl;



public class LoginServlet extends HttpServlet {
	
	public void doPost(HttpServletRequest req , HttpServletResponse res) throws IOException, ServletException
	{
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		String userName = req.getParameter("uname");
		String password = req.getParameter("password");
		
		LoginService ls = new LoginServiceImpl();
		User reg = ls.validateUser(userName , password);
		
		
		
		if(reg != null)
		{
			RequestDispatcher rd = req.getRequestDispatcher("ShowProduct");
			rd.forward(req, res);
		}
		else
		{
			out.println("<h2> Invalid Credential </h2>");
			RequestDispatcher rd = req.getRequestDispatcher("index.html");
			rd.include(req, res);
		}
	}
	
	
	
	

}