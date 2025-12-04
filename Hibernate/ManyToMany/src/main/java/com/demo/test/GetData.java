package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.demo.beans.Employee;
import com.demo.beans.Project;

public class GetData {

	public static void main(String[] args) {
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		System.out.println("Before");
		Project p1 = session.get(Project.class, 11);
		System.out.println("After");
		System.out.println(p1);
		
		
		System.out.println("Before emp");
		Employee e1=session.get(Employee.class, 3);
		System.out.println("After emp");
		System.out.println(e1);
		//System.out.println(e1.getPset());
		
		tr.commit();
		session.close();
		sf.close();


	}

}
