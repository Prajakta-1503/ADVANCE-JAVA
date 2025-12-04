package com.demo.service;

import java.util.List;

import com.demo.beans.MyProduct;

public interface ProductService {

	boolean addNewProduct();

	List<MyProduct> displayAll();

	

	MyProduct findById(int pid);

	boolean modifyById(double price, int qty, int pid);

	boolean deleteById(int pid);

	List<MyProduct> sortByPrice();

}
