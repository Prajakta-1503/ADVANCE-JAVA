package com.demo.test;
import com.demo.beans.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestAddEmployee {
	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		Employee e1 = new Employee("Pappu",34558.8,"HR",22);
		Employee e2 = new Employee("Raju",34658.8,"HR",23);
		Employee e3 = new Employee("Sonu",31518.8,"Manager",27);
		Employee e4 = new Employee("Monu",156376.8,"Manager",28);
		
		session.save(e1);
		session.save(e2);
		session.save(e3);
		session.save(e4);
		tr.commit();
		session.close();
		sf.close();
		
		
	}
	

}
