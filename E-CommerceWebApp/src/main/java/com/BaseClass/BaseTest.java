package com.BaseClass;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseTest {
	
	protected WebDriver driver;
	
	@BeforeMethod
	@Parameters({ "browser" })
	public void setup(String browser) throws MalformedURLException, URISyntaxException{
		
		if (browser.equalsIgnoreCase("Chrome")) {
			ChromeOptions options = new ChromeOptions();
			driver = new RemoteWebDriver(new URI("http://localhost:4444").toURL(), options);
			System.out.println("chrome launched");
		}

		else if (browser.equalsIgnoreCase("FireFox")) {
			FirefoxOptions options = new FirefoxOptions();
			driver = new RemoteWebDriver(new URI("http://localhost:4444").toURL(), options);

			System.out.println("firefox launched");
		}

		else if (browser.equalsIgnoreCase("Edge")) {
			EdgeOptions options = new EdgeOptions();
			driver = new RemoteWebDriver(new URI("http://localhost:4444").toURL(), options);
			System.out.println("edge launched");
		}

		else {
			System.out.println("Invalid borwser");
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://bstackdemo.com");				
		
	}
	
	@AfterMethod
	public void teardown() {
		
		driver.quit();
	}

}
