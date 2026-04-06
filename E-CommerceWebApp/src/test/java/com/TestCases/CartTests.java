package com.TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.BaseClass.BaseTest;
import com.PagesPOM.LoginPage;
import com.PagesPOM.ProductPage;

public class CartTests extends BaseTest {
	
	
  @Test
  public void TC04_AddsingleItem() throws InterruptedException {
	  
	  LoginPage login = new LoginPage(driver);
	  login.validCred();
	  
	  ProductPage addSingleItem = new ProductPage(driver);	  
	  addSingleItem.AddItem();	 
		 
	  Assert.assertEquals(addSingleItem.Cartquantity(),"1");	
  }
  @Test
  public void TC05_AddMultipleItem() {
	  
	  LoginPage login = new LoginPage(driver);
	  login.validCred();
	  
	  ProductPage addMultiItem = new ProductPage(driver);	  
	  addMultiItem.AddMultiItem();	  
	  
	  Assert.assertEquals(addMultiItem.Cartquantity(),"4");	  
  }
  
  @Test
  public void TC06_RemoveItem() {
	  
	  LoginPage login = new LoginPage(driver);
	  login.validCred();
	  
	  ProductPage addSingleItem = new ProductPage(driver);	  
	  addSingleItem.AddItem();	
	  
	  addSingleItem.RemoveItem();
	  
  }
}
