package com.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class ProductTest {

	public static void main(String[] args) {
		SessionFactory sessionFactory=HibernateUtil.getSessionFactory();
		Session session=sessionFactory.openSession();
		Transaction tx=session.beginTransaction();
		Product pr=new Product();
		pr.setpId(112);
		pr.setpName("car");
		pr.setPrize(400000);
		session.persist(pr);
		tx.commit();
		session.close();
		
		HibernateUtil.shutdown();
	}

}
