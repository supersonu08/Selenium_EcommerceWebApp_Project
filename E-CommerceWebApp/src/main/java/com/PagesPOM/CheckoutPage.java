package com.PagesPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
	
  WebDriver driver;
  
//CONSTRUCTOR	
	public CheckoutPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
//LOCATORS
@FindBy(xpath ="//div[@class='buy-btn']")
private WebElement Checkoutbtn;

@FindBy(id ="firstNameInput")
private WebElement Firstname;

@FindBy(id ="lastNameInput")
private WebElement Lastname;

@FindBy(id ="addressLine1Input")
private WebElement Address;

@FindBy(id ="provinceInput")
private WebElement State;

@FindBy(id ="postCodeInput")
private WebElement PostalCode;

@FindBy(xpath ="//button[@type='submit']")
private WebElement Submitbtn;

@FindBy(xpath ="//span[@class='bag bag--float-cart-closed']")
private WebElement ViewCart;

//ACTIONS	
public void Checkoutbtn() {
	
	Checkoutbtn.click();
}

public void EnterName(String fn,String ls) {
	
	Firstname.sendKeys(fn);
	Lastname.sendKeys(ls);	
}

public void Details(String add,String state,String postal) {
	
	Address.sendKeys(add);
	State.sendKeys(state);
	PostalCode.sendKeys(postal);
}
public void Carticon() {
	ViewCart.click();
}
public void PlaceOrder() {
	
	Submitbtn.click();
}
}
