package com.kodnest.ProductManagementSystem;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "product")

public class Product {
	
	 @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
   int id;
	  @Column
   String productname;
	  @Column
   int productprice;
	  @Column
   int productstock;
	  @Column
   String productdescription;
	  @Column
   String productimgurl;
   
   
   /**
 * 
 */
public Product() {
	super();
}


   /**
 * @param productname
 * @param productprice
 * @param productstock
 * @param productdescription
 * @param productimgurl
 */
public Product(String productname, int productprice, int productstock, String productdescription,
		String productimgurl) {
	super();
	this.productname = productname;
	this.productprice = productprice;
	this.productstock = productstock;
	this.productdescription = productdescription;
	this.productimgurl = productimgurl;
}


   /**
    * @param id
    * @param productname
    * @param productprice
    * @param productstock
    * @param productdescription
    * @param productimgurl
    */
   public Product(int id, String productname, int productprice, int productstock, String productdescription,
		String productimgurl) {
	super();
	this.id = id;
	this.productname = productname;
	this.productprice = productprice;
	this.productstock = productstock;
	this.productdescription = productdescription;
	this.productimgurl = productimgurl;
   }


   public int getId() {
	return id;
   }


   public void setId(int id) {
	this.id = id;
   }


   public String getProductname() {
	return productname;
   }


   public void setProductname(String productname) {
	this.productname = productname;
   }


   public int getProductprice() {
	return productprice;
   }


   public void setProductprice(int productprice) {
	this.productprice = productprice;
   }


   public int getProductstock() {
	return productstock;
   }


   public void setProductstock(int productstock) {
	this.productstock = productstock;
   }


   public String getProductdescription() {
	return productdescription;
   }


   public void setProductdescription(String productdescription) {
	this.productdescription = productdescription;
   }


   public String getProductimgurl() {
	return productimgurl;
   }


   public void setProductimgurl(String productimgurl) {
	this.productimgurl = productimgurl;
   }


   @Override
   public int hashCode() {
	return Objects.hash(id, productdescription, productimgurl, productname, productprice, productstock);
   }


   @Override
   public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Product other = (Product) obj;
	return id == other.id && Objects.equals(productdescription, other.productdescription)
			&& Objects.equals(productimgurl, other.productimgurl) && Objects.equals(productname, other.productname)
			&& productprice == other.productprice && productstock == other.productstock;
   }


   @Override
   public String toString() {
	return "Product [id=" + id + ", productname=" + productname + ", productprice=" + productprice + ", productstock="
			+ productstock + ", productdescription=" + productdescription + ", productimgurl=" + productimgurl
			+ ", getId()=" + getId() + ", getProductname()=" + getProductname() + ", getProductprice()="
			+ getProductprice() + ", getProductstock()=" + getProductstock() + ", getProductdescription()="
			+ getProductdescription() + ", getProductimgurl()=" + getProductimgurl() + ", hashCode()=" + hashCode()
			+ ", getClass()=" + getClass() + ", toString()=" + super.toString() + "]";
   }
   
   
   
}
