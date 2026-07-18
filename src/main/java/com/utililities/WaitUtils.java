package com.utililities;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;

	public class WaitUtils {

	    private WebDriver driver;
	    private WebDriverWait wait;

	    public WaitUtils(WebDriver driver) {
	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    }

	    // Wait until element is visible
	    public WebElement waitForVisibility(By locator) {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	    }
	    
	    public List<WebElement> waitForVisibilityMultiple(By locator) {
	        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	    }

	    // Wait until element is clickable
	    public WebElement waitForClickability(By locator) {
	        return wait.until(ExpectedConditions.elementToBeClickable(locator));
	    }

	    // Wait until element disappears
	    public boolean waitForInvisibility(By locator) {
	        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	    }

	    // Wait for page title
	    public boolean waitForTitle(String title) {
	        return wait.until(ExpectedConditions.titleIs(title));
	    }

	    // Wait for URL
	    public boolean waitForUrl(String url) {
	        return wait.until(ExpectedConditions.urlContains(url));
	    }
	}


