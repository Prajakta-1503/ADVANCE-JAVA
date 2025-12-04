package com.demo.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.beans.Product;
import com.demo.service.ShowProductImpl;
import com.demo.service.ShowProductService;

public class AddProduct extends HttpServlet{
      public void doPost(HttpServletRequest req , HttpServletResponse res) throws ServletException
      {
    	  res.setContentType("text/html");
    	  try {
			PrintWriter out = res.getWriter();
			int id = Integer.parseInt(req.getParameter("pid"));
			String desc = req.getParameter("pname");
			double price = Double.parseDouble(req.getParameter("price"));
			
			Product p = new Product(id, desc ,price);
			ShowProductService sservice = new ShowProductImpl();
			boolean status = sservice.add(p);
			
			
			RequestDispatcher rd = req.getRequestDispatcher("ShowProduct");
			rd.forward(req,res);
			
			if(status)
			{
				out.print("Product Added Successfully ");
			}
			else
			{
				out.print("Product Not Added");
			}
			
			
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
      }
}