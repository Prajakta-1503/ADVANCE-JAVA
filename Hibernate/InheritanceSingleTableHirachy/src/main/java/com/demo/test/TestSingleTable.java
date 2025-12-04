package com.demo.test;

import java.time.LocalDate;
import com.demo.beans.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestSingleTable {

	public static void main(String[] args) {

		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		Product p1=new PerishableProduct(11,"lays",34,45,LocalDate.of(2025,11,11),LocalDate.of(2025,12,11));
		Product p2=new NonPerishable(12,"chair",37,4567,LocalDate.of(2025,11,11),11);
		
		
		session.save(p1);
		session.save(p2);
		
		tr.commit();
		session.close();
		sf.close();

	}

}
