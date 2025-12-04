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
		Product p1 = new Product(1,"abc",34,45.6,LocalDate.of(2025, 12, 12));
		Product p2 = new Product(2,"poq",89,4534.6,LocalDate.of(2025, 11, 12));
		Product p3 = new Product(3,"pgq",6,46.6,LocalDate.of(2025, 11, 8));
		Product p4 = new Product(4,"pboq",46,446.6,LocalDate.of(2025, 11, 9));
		
		
		PerishableProduct ps = new PerishableProduct(5,"pboq",46,446.6,LocalDate.of(2025, 11, 9),LocalDate.of(2025, 11, 9));
		PerishableProduct ps1= new PerishableProduct(6,"hdf",46,446.6,LocalDate.of(2025, 11, 9),LocalDate.of(2025, 11, 9));
		
		NonPerishable nps= new NonPerishable(16,"abc",34,45.6,LocalDate.of(2025, 12, 12),7);
		NonPerishable nps1= new NonPerishable(18,"athr",34,45.6,LocalDate.of(2025, 12, 12),7);
		session.save(p1);
		session.save(p2);
		session.save(p3);
		session.save(p4);
		session.save(ps);
		session.save(ps1);
		session.save(nps);
		session.save(nps1);
		tr.commit();
		session.close();
		sf.close();

	}

}
