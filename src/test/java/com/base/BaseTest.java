package com.base;

import org.testng.annotations.Test;

import com.utililities.ConfigReader;
import com.utililities.WebDriverFactory;

import org.testng.annotations.BeforeTest;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	
	protected WebDriver driver;
  
	

  @BeforeMethod
  public void setUp() {
	  driver = WebDriverFactory.initializeDriver(ConfigReader.getProperty("browser"));
	  System.out.println("Driver initialized = " + driver);
	  driver.manage().window().maximize();
driver.get(ConfigReader.getProperty("url"));
  }
  public WebDriver getDriver() {
	  System.out.println("getDriver() = " + driver);
	    return driver;
	}
  @AfterClass
  public void tearDown() {
	  if(!(driver==null)) {
		  driver.quit();
		  
		  
	  }
  }

}
