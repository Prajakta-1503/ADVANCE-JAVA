package com.demo.test;

import java.util.List;
import java.util.Scanner;

import com.demo.beans.MyProduct;
import com.demo.service.*;

public class ProductTest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice = 0;
		ProductService pservice = new ProductServiceImpl();
		do {
			System.out.println("---------Menu-----------");
			System.out.println("1. add new product");
			System.out.println("2. Display All");
			System.out.println("3. Find By Id");
			System.out.println("4. Modify By Id");
			System.out.println("5. Sort By Price");
			System.out.println("6.Delete By ID ");
			System.out.println("Exit");
			System.out.println(" Enter Your Choice");
			choice = sc.nextInt();

			switch (choice) {
			case 1 -> {
				boolean status = pservice.addNewProduct();
				if(status) {
					System.out.println("Added Successfully");
				}else {
					System.out.println("Not Added");
				}

			}
			case 2 -> {
				List<MyProduct> plist = pservice.displayAll();
				plist.forEach(System.out::println);

			}
			case 3 -> {
				System.out.println("Enter A Product ID ");
				int pid = sc.nextInt();

			 MyProduct p = pservice.findById(pid);
				if(p!=null) {
					System.out.println(p);
				}System.out.println("Not Found");
			}
			case 4 -> {
				System.out.println("Enter A Price For Modify");
				double price = sc.nextDouble();
				System.out.println("Enter A Qty For Modify");
				int qty= sc.nextInt();
				System.out.println("Enter A Id For Modify");
				int pid = sc.nextInt();
				boolean status = pservice.modifyById(price,qty,pid);
				if(status) {
					System.out.println("Update Successfully");
				}else {
					System.out.println("Not Found");
				}
				

			}
			case 5 -> {
				List<MyProduct> plist = pservice.sortByPrice();
				plist.forEach(System.out::println);


			}
			case 6 ->{
				System.out.println("Enter A Id For Delete");
				int pid = sc.nextInt();
				boolean status = pservice.deleteById(pid);
				if(status) {
					System.out.println("Delete Successfully");
				}else {
					System.out.println(" Id Not Find");
				}
				
			}
			case 7-> {
				System.out.println("Thankuu For Visiting");

			}
			default ->{
				System.out.println("Wrong Choice ");
			}
			

			}

		} while (choice != 8);
	}

}
