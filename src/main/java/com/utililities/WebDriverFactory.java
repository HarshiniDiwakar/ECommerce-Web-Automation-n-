package com.utililities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverFactory {
	
	public static WebDriver initializeDriver(String browser) {
		WebDriver driver;
		
		switch(browser.toLowerCase()) {
		
		case "chrome":
			
			driver = new ChromeDriver();
			break;
			
		case "edge":
			
			driver = new EdgeDriver();
			break;
			
		case "firefox":
			
			driver = new FirefoxDriver();
			break;
			
		default:
			throw new IllegalArgumentException("Invalid Browser :" +browser);
			
			}
		
		driver.manage().window().maximize();
		
		return driver;
		
	}

}
