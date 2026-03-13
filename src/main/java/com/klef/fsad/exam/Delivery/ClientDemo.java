package com.klef.fsad.exam.Delivery;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

import com.klef.fsad.exam.Delivery.Delivery;

public class ClientDemo 
{
	public static void main(String[] args)
	{
		ClientDemo cd = new ClientDemo();
		//cd.addelivery();
		cd.deletebypositionalparams();
	}
	public void addelivery()
	{
		Configuration cfg = new Configuration();
		cfg.configure("hql.cfg.xml");
		
		SessionFactory sf = cfg.buildSessionFactory();
		
		Session session = sf.openSession();
		
		  Delivery  s = new Delivery();   // Transient State
	       s.setId(1021);
	       s.setName("Sakethdd");
	       s.setStatus("Compsdfcdsleted");
	       s.setDate("13/03/dc2026");
	       
	       
	       Transaction t = session.beginTransaction();
	            
	       session.persist(s);    // Persistent State
	            
	       t.commit();
	            
	       System.out.println("Added Successfully");
           
	       session.close();  // Detached State
	       sf.close();
	}
	
	public void deletebypositionalparams()
	{
		 Configuration cfg = new Configuration();
	      cfg.configure("hql.cfg.xml");
	           
	      SessionFactory sf = cfg.buildSessionFactory();
	           
	      Session session = sf.openSession();
	      
	      Transaction t = session.beginTransaction();
	      
	      Scanner sc = new Scanner(System.in);
	      System.out.println("Enter delivery ID:");
	      int sid = sc.nextInt();
	      
	      // updating product name & stock based on the product id
	      
	      String hql = "delete from Delivery where id=?1";
	      
	      MutationQuery qry = session.createMutationQuery(hql);
	      
	      qry.setParameter(1, sid);
	      
	      int n = qry.executeUpdate(); // n indicates number of records updated
	      
	      t.commit();
	      
	      if(n>0)
	      {
	    	  System.out.println(n+" details Deleted Successfully");
	      }
	      else
	      {
	    	  System.out.println(" ID not Found"); 
	      }
	      
	      sc.close();
	      session.close();
	      sf.close();
	}
}
