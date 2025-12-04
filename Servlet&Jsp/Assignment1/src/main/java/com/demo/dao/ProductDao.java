package com.demo.dao;

import java.util.List;

import com.demo.beans.Product;

public interface ProductDao {

	List<Product> display();


	boolean addProduct(Product p);


	Product findById(int pid);


	boolean updateById(Product p);


	boolean remove(int id);

}