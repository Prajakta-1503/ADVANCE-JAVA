package com.demo.service;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

import com.demo.dao.*;
import com.demo.beans.*;

public class ProductServiceImpl implements ProductService {
	private ProductDao pdao ;
	public ProductServiceImpl() {
		pdao = new ProductDaoImpl();
	}
	@Override
	public boolean addNewProduct() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Product id");
		int pid = sc.nextInt();
		System.out.println("Enter Product Name");
		String pname = sc.next();
		System.out.println("Enter Product Qty");
		int qty = sc.nextInt();
		System.out.println("Enter Product Price");
		double price = sc.nextDouble();
		System.out.println("Enter Product mfgDate dd/mm/yyyy");
		String msfdate = sc.next();
		LocalDate ldt = LocalDate.parse(msfdate,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		MyProduct p = new MyProduct(pid,pname,qty,price,ldt);
		return pdao.save(p);
	}
	@Override
	public List<MyProduct> displayAll() {
		// TODO Auto-generated method stub
		return pdao.displayAll();
	}
	@Override
	public MyProduct findById(int pid) {
		// TODO Auto-generated method stub
		return pdao.findById(pid);
	}
	@Override
	public boolean modifyById(double price, int qty, int pid) {
		// TODO Auto-generated method stub
		return pdao.modifyById(price,qty,pid);
	}
	@Override
	public boolean deleteById(int pid) {
		// TODO Auto-generated method stub
		return pdao.deleteById(pid);
	}
	@Override
	public List<MyProduct> sortByPrice() {
		// TODO Auto-generated method stub
		return pdao.sortByPrice();
	}
	
	
	

}
