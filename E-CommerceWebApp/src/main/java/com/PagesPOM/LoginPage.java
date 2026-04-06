package com.PagesPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage  {
	
	WebDriver driver;
	
//CONSTRUCTOR	
public LoginPage(WebDriver driver) {
	
	this.driver = driver;
    PageFactory.initElements(driver, this);
}

//LOCATORS

@FindBy(xpath ="//*[@id=\"signin\"]")	
private WebElement Signup;

@FindBy(id ="username")	
private WebElement usdropdown;

@FindBy(xpath ="//div[text()='demouser']")	
private WebElement vUsername;

@FindBy(xpath ="//div[text()='fav_user']")	
private WebElement invUsername;

@FindBy(id ="password")	
private WebElement pwdropdown;

@FindBy(xpath ="//div[text()='testingisfun99']")	
private WebElement vPassword;


@FindBy(id ="login-btn")	
private WebElement Loginbtn;

@FindBy(css="h3.api-error")
private WebElement errmsg;



//ACTIONS
public void validCred() {
	
	Signup.click();
	usdropdown.click();
	vUsername.click();
	pwdropdown.click();
	vPassword.click();
	Loginbtn.click();

}

public void invalidCred() {
	
	Signup.click();
	usdropdown.click();
	invUsername.click();
	pwdropdown.click();
	vPassword.click();
	Loginbtn.click();

}
public void emptyCred() {
	
	Signup.click();
	Loginbtn.click();
    
}

public String errormessage()
{
	return errmsg.getText();
}
}
