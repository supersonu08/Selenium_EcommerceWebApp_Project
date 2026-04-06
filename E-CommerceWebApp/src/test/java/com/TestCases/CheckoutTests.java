package com.TestCases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.BaseClass.BaseTest;
import com.PagesPOM.CheckoutPage;
import com.PagesPOM.LoginPage;
import com.PagesPOM.ProductPage;

public class CheckoutTests extends BaseTest {
  @Test
  public void TC07_PlaceOrder() throws InterruptedException  {
	  
	  LoginPage login = new LoginPage(driver);
	  login.validCred();
	  
	  ProductPage addSingleItem = new ProductPage(driver);	  
	  addSingleItem.AddItem();	
	  
	  CheckoutPage checkout = new CheckoutPage(driver);
	  checkout.Checkoutbtn();	  
	  
	  checkout.EnterName("Naveen","Pargi");
	  checkout.Details("INDIA","RAJASTHAN","313002");
	  checkout.PlaceOrder();
	  
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	  wait.until(ExpectedConditions.urlContains("confirmation"));
	  
	  Assert.assertTrue(driver.getCurrentUrl().contains("confirmation"));
  }
  
  @Test
  public void TC08_noItemsCheckout() throws InterruptedException  {
	  
	  LoginPage login = new LoginPage(driver);
	  login.validCred();	
	  
	  
	  CheckoutPage checkout = new CheckoutPage(driver);
	  checkout.Carticon();
	  checkout.Checkoutbtn();

	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	  wait.until(ExpectedConditions.urlContains("true"));

	  Assert.assertFalse(driver.getCurrentUrl().contains("true"));
  }


}
