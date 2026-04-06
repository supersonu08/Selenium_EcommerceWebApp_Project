package com.TestCases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.BaseClass.BaseTest;
import com.PagesPOM.LoginPage;

public class LoginTests extends BaseTest {
		
  @Test
  public void TC01_validLoginTest() {
	  
	 LoginPage loginpage = new LoginPage(driver);
	 loginpage.validCred();
	 
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	 wait.until(ExpectedConditions.urlContains("true"));

	 Assert.assertTrue(driver.getCurrentUrl().contains("true"));
  }
  
  @Test
  public void TC02_invalidLoginTest() {
	  
	 LoginPage loginpage = new LoginPage(driver);
	 loginpage.invalidCred();
	 
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	  wait.until(ExpectedConditions.urlContains("true"));

	  Assert.assertFalse(driver.getCurrentUrl().contains("true"));
  }
 
  @Test
  public void TC03_emptyLoginTest() {
	  
	 LoginPage loginpage = new LoginPage(driver);
	 loginpage.emptyCred();
	 
	 Assert.assertFalse(loginpage.errormessage().contains("Invalid"));
	 	 
  }
  
  
}
