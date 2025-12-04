package com.demo.test;
import com.demo.beans.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestOneToOne {
	public static void main(String[] args) {
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		Address a1=new Address("Baner","Pune","410011");
		MyUser u1=new MyUser(1,"abc","1111",a1);
		Address a2=new Address("Katraj","Pune","412218");
		MyUser u2=new MyUser(2,"Kailas","68765",a2);
		session.save(a1);
		session.save(u1);
		session.save(a2);
		session.save(u2);
		tr.commit();
		session.close();
		sf.close();
		
		
		
	}
	
}
