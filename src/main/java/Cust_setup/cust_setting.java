package Cust_setup;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class cust_setting {

	public static void main(String[] args) {

		Configuration cfg = new Configuration();
		cfg.configure();
		System.out.println("configuration done!!!!");
		SessionFactory ssnfct = cfg.buildSessionFactory();

		Session ssn = ssnfct.openSession();
		Transaction tx = ssn.beginTransaction();
		Customer emp = new Customer(1, "Alok",  50000,"dev");
		ssn.save(emp);
		tx.commit();
		System.out.println("configuration done!!!!");

		
		Customer e1=ssn.get(Customer.class, 1);
		System.out.println("Data Saved Successfully");
		System.out.println("e1 >>> " +e1);
	}
}