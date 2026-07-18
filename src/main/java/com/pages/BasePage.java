package com.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utililities.ConfigReader;
import com.utililities.WaitUtils;

public class BasePage {
	
	protected WebDriver driver;
	protected WaitUtils wait;
	
	public BasePage(WebDriver driver) {
		
		this.driver=driver;
		this.wait = new WaitUtils(driver);
		
		int explicitWait =Integer.parseInt(ConfigReader.getProperty("explicitWait"));

		    //this.wait =new WebDriverWait(driver,Duration.ofSeconds(explicitWait));
	}
	
	protected void click(By locator) {
		
		wait.waitForVisibility(locator).click();
	}
	
	protected void type(By locator,String text) {
		

		wait.waitForVisibility(locator).sendKeys(text);
	}
	
	protected String getText(By locator) {
		
		 return wait.waitForVisibility(locator).getText();
	}
	
	protected List<WebElement> getElements(By locator) {

	    return wait.waitForVisibilityMultiple(locator);

	}
	
	protected void selectByValue(By locator,String value) {
		
		WebElement dropdown =wait.waitForVisibility(locator);
		
		Select s = new Select(dropdown);
		
		s.selectByValue(value);
		
	}
	
	protected boolean isDisplayed(By locator) {

	    try {

	        return wait.waitForVisibility(locator).isDisplayed();

	    }

	    catch (TimeoutException e) {

	        return false;

	    }

	}
	
	

}
