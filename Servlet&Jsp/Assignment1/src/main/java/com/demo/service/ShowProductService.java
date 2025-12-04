package com.demo.service;

import java.util.List;

import com.demo.beans.Product;

public interface ShowProductService {

	List<Product> showProduct();

	boolean add(Product p);

	Product getPid(int pid);

	boolean update(Product p);

	boolean delete(int id);

	

}