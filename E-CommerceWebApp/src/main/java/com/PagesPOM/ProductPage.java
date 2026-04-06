package com.PagesPOM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
	
	WebDriver driver;
//CONSTRUCTOR	
	public ProductPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
//LOCATORS
@FindBy(xpath="(//div[@class='shelf-item__buy-btn'])[3]")
private WebElement additem3;

@FindBy(xpath="(//div[@class='shelf-item__buy-btn'])[5]")
private WebElement additem5;

@FindBy(xpath="(//div[@class='shelf-item__buy-btn'])[7]")
private WebElement additem7;

@FindBy(xpath="(//div[@class='shelf-item__buy-btn'])[9]")
private WebElement additem9;

@FindBy(xpath="(//div[@class='shelf-item__buy-btn'])[11]")
private WebElement additem11;

@FindBy(xpath="//span[@class='bag__quantity']")
private WebElement cartCount;

@FindBy(xpath="//div[@class='shelf-item__del']")
private WebElement RemoveItem;




//ACTIONS
public void AddItem() {
	
	additem3.click();	
}

public void AddMultiItem() {
	
	additem5.click();
	additem7.click();
	additem9.click();
	additem11.click();
}
public void RemoveItem() {
	RemoveItem.click();
}
public String Cartquantity() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    return wait.until(ExpectedConditions.visibilityOf(cartCount)).getText();
	//return cartCount.getText();
}

}
