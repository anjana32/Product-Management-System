package com.kodnest.ProductManagementSystem;

import java.util.Scanner;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
HibernateApp app = new HibernateApp();
    	
    	while(true) {
    		System.out.println("1. Add Product");
    		System.out.println("2. get Product");
    		System.out.println("3. Delete product");
    		System.out.println("4. update product");
    		System.out.println("5. Exit");
    		
    		System.out.println("Enter your choice");
    		
    		int choice = sc.nextInt();
    		sc.nextLine();
    		
    		switch (choice) {
    		   case 1: 
    			   app.addProduct();
    			   break;
    			   
    		   case 2:
    			   app.getProduct();
    			   break;
    			   
    		   case 3:
    			   app.deleteProduct();
    			   break;
    			 
    		   case 4:
    			   app.updateProduct();
    			   break;
    			   
    		   case 5:
    	            System.out.println("Exiting program...");
    	            sc.close();                       
    	            System.exit(0);                    
    	            break;
    			   
    		   default:
    			   System.out.println("Invalid choice");
    		}
    	}
    	
    }
    }

