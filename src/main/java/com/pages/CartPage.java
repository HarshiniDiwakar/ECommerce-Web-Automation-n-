package com.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

	public CartPage(WebDriver driver) {
		super(driver);
		
	}
	
	private final By productName = By.xpath("//p[@class=\"title\"]");
	private final By productPrice = By.xpath("//div[contains(@class,\"sub-price\")]//p");
    private final By Quantity = By.xpath("//p[@class='desc'][contains(.,'Quantity')]");
   // private final By removeButton = By.xpath("//div[contains(@class,\"del\")]/ancestor::div[@class=\"shelf-item\"]");
    private final By removeButton=By.className("shelf-item__del");
    private final By cartEmptyMessage = By.className("shelf-empty");
    private final By checkoutButton = By.className("buy-btn");
    private final By subTotal = By.xpath("//div[@class=\"sub-price\"]/p");
    private final By continueShoppingbutton = By.xpath("//div[text()=\"Continue Shopping\"]");
    public String getProductName() {

        return getText(productName);

    }
    public List<String> getProductNames() {

        List<String> productNames = new ArrayList<>();

        for (WebElement product : getElements(productName)) {

            productNames.add(product.getText());

        }

        return productNames;
    }
    
    public String getProductPrice() {

        return getText(productPrice);

    }
    
    public String getQuantity() {

        return getText(Quantity);

    }
    
    public boolean isProductPresent(String productName) {

        return driver.findElements(
                By.xpath("//p[normalize-space()='" + productName + "']")).size() > 0;

    }
    
    public void removeProduct(String productName) {

        click(removeButton(productName));

    }
    
   
    private By removeButton(String productName) {
        return By.xpath("//p[text()='" + productName + "']/ancestor::div[@class='shelf-item']//div[contains(@class,'shelf-item__del')]");
    }
	public String isCartEmpty() {
    	
    	return getText(cartEmptyMessage);
    }
	
	public void checkOut() {
		click(checkoutButton);
	}
	
	public String displaySubTotalValue() {
		
		return getText(subTotal);
	}
	
	public boolean isContinueShoppingDisplayed() {
		
		 wait.waitForVisibility(continueShoppingbutton);
	    return isDisplayed(continueShoppingbutton);

	}
	
	
}
