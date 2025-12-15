import org.hibernate.Hibernate;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.Session;

import com.hibernate.Employee;
import com.hibernate.HibernateUtil;

public class EmployeeUpdate {
    public static void main(String[] args){
        SessionFactory sessionFactory=HibernateUtil.getSessionFactory();
        Session session=sessionFactory.openSession();
        Transaction tx=session.beginTransaction();
        Employee emp=session.get(Employee.class,101);
        emp.setSalary(3000);
        session.merge(emp);
        tx.commit();
        session.close();
        System.out.println("data updated");
; 
    }
    
}
