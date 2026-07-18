package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePage {

	public ProductPage(WebDriver driver) {
		super(driver);
		}
	
     private final By searchBox = By.xpath("//input[@placeholder=\"Search\"]");
     private final By searchButton = By.xpath("//input[@placeholder='Search']/following-sibling::button");
     private final By orderByDropdown = By.tagName("select");
     private final By cartButton =  By.cssSelector(".float-cart");
     private final By cartCount = By.className("bag__quantity");
     
     
     public void searchInputAndClick (String product) {
    	 type(searchBox,product);
    	 click(searchButton);
     }
     
     public void addProductToCart(String productName) {

    	    By addToCart = By.xpath("//p[normalize-space()='" + productName + "']" +"/ancestor::div[contains(@class,'shelf-item')]" +"//div[contains(@class,'buy-btn')]" );

    	    click(addToCart);
    	}
     
     public String getCartCount() {
    	 return getText(cartCount);
     }
     
     
     public void selectBrand(String brand) {

    	    click(By.xpath("//span[text()='" + brand + "']"));

    	}
     
     
     
     public void sortProducts(String option) {
    	 
    	 selectByValue(orderByDropdown,option);
     }
     
    /* public void openCart() {
    	// WebElement cart =wait.until(ExpectedConditions.elementToBeClickable(cartButton));

    		    cart.click();
    		   // wait.until(ExpectedConditions.visibilityOfElementLocated(continueShoppingButton));
    	 
     }*/
     
     public void openCart() {

    	    click(cartButton);

    	   // wait.until(ExpectedConditions.visibilityOfElementLocated(continueShoppingButton));
    	}
     

}
