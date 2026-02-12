package com.kodnest.ProductManagementSystem;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;




public class HibernateApp {
	
	SessionFactory factory;
	Scanner scan = new Scanner(System.in);
	
	 public HibernateApp() {
		factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	}
	 
	 public void addProduct() {
		 Scanner sc = new Scanner(System.in);
         System.out.println("Enter name, Price, stock, description, url");
        Product product = new Product (sc.next(), sc.nextInt(), sc.nextInt(), sc.next(), sc.next());
         
         // step-1
         Session session = factory.openSession();
         Transaction trans = session.beginTransaction();
         session.persist(product);
         
         trans.commit();
         
         session.close();
         factory.close();
	 }
	 
	 public void getProduct() {
		 
	       Session session = factory.openSession();
	       Transaction trans = session.beginTransaction();
	       System.out.println("Enter the ID to fetch");
	       Product product= session.get(Product.class, scan.nextInt());
	       System.out.println(product);
	       trans.commit();
	       session.close();
	       factory.close();
	 }
	 
	 public void updateProduct() {
		 Scanner sc = new Scanner(System.in);
		   System.out.println("Enter mentor ID to update");
		   int id = sc.nextInt();
	       Session session = factory.openSession();
	       Transaction trans = session.beginTransaction();
	       
	       Product product = session.get(Product.class, id);
	       
	       if(product == null) {
	    	   System.out.println("Product not found");
	       } 
	       
	       System.out.println("Select field to update");
	       System.out.println("1. Name");
	       System.out.println("2. Price");
	       System.out.println("3. Stock");
	       System.out.println("4. description");
	       System.out.println("5. imageurl");
	       
	       System.out.println("Enter your choice");
	       int choice2 = sc.nextInt();
	       sc.nextLine();
	       
	       switch(choice2) {
	          case 1:
	        	  System.out.println("Enter new name");
	        	  product.setProductname(sc.nextLine());
	        	  break;
	        	  
	           case 2:
	        	  System.out.println("Enter new PRice");
	        	  product.setProductprice(sc.nextInt());
	        	  break;
	        	  
	           case 3:
	        	   System.out.println("Enter new stock");
	        	   product.setProductstock(sc.nextInt());
	        	   break;
	        	   
	           case 4:
	        	   System.out.println("Enter new description");
	        	   product.setProductdescription(sc.nextLine());
	        	   break;
	        	   
	           case 5:
	        	   System.out.println("Enter new url");
	        	   product.setProductimgurl(sc.nextLine());
	        	   break;
	        	   
	           
	          
	           default:
	        	   System.out.println("Invalid Choice");
	       }
	       
	      // session.update(mentor);
	      // persist also can be used
	       session.merge(product);
	       trans.commit();
	       session.close();
	       System.out.println("product Updated Sucessfully!!");
	   }
	 
	 public void deleteProduct() {
		 Scanner sc = new Scanner(System.in);
		   System.out.println("Enter mentor ID to delete");
		   int id = sc.nextInt();
		   sc.nextLine();
		   
	       Session session = factory.openSession();
	       Transaction trans = session.beginTransaction();
	       
	       Product product = session.get(Product.class, id);
	       
	       if(product != null) {
	    	   //session.delete(mentor);
	    	   session.remove(product);
	    	   
	    	   System.out.println("Product deleted successfully");
	    	   
	       } else {
	    	   System.out.println("product not found");
	       }
	       
	       trans.commit();
	       
	       session.close();
	       factory.close();
	   }
	 }
	 


