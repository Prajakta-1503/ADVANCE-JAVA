package com.demo.dao;

import java.util.List;

import com.demo.beans.MyProduct;

public interface ProductDao  {

	boolean save(MyProduct p);

	List<MyProduct> displayAll();

	MyProduct findById(int pid);

	boolean modifyById(double price, int qty, int pid);

	boolean deleteById(int pid);

	List<MyProduct> sortByPrice();

}
