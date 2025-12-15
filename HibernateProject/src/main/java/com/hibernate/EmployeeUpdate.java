package com.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class EmployeeUpdate {
	public static void main(String[] args) {
		SessionFactory sessionFactory=HibernateUtil.getSessionFactory();
		Session session=sessionFactory.openSession();
		Transaction tx=session.beginTransaction();
		//method1
		Employee emp=session.get(Employee.class, 101);
		emp.setSalary(8600.0);
		session.merge(emp);
		
		
		
	}

}
