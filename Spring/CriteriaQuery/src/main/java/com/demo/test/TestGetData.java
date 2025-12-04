package com.demo.test;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Employee;

public class TestGetData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		
		CriteriaBuilder cb = session.getCriteriaBuilder();
		CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
		Root<Employee> root=cq.from(Employee.class);
		
		
		cq.select(root)
		.where(cb.or(
				cb.equal(root.get("age"), 23),
				cb.equal(root.get("dept"), "HR"))
				
				);
		List<Employee> elist=session.createQuery(cq).getResultList();
		elist.forEach(System.out::println);
		
		
		System.out.println("---------------------------------------------");
		cq.where(
			    cb.or(
			    		//This will select all entities where the ename attribute starts with the letter 'P'
			        cb.like(root.get("ename"), "p%"),
			        cb.like(root.get("ename"), "R%") 
			    )
			);
		List<Employee> elist1 = session.createQuery(cq).getResultList();
		elist1.forEach(System.out::println);
		
		
		System.out.println("----------------------------------------");
		
		cq.select(root)
		  .where(
		      cb.and(
		          cb.equal(root.get("dept"), "HR"),
		          cb.or(
		               cb.gt(root.get("sal"),  34658.8),
		              cb.lt(root.get("age"), 23)
		          )
		      )
		  );

		List<Employee> elist2 = session.createQuery(cq).getResultList();
		elist2.forEach(System.out::println);
		
		tr.commit();
		session.close();
		sf.close();

	}

}
