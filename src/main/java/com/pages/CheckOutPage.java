package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutPage extends BasePage{

	public CheckOutPage(WebDriver driver) {
		super(driver);
		
	}
	
	private final By firstName = By.id("firstNameInput");
	private final By lastName = By.id("lastNameInput");
	private final By addressInput = By.id("addressLine1Input");
	private final By provinceInput = By.id("provinceInput");
	private final By postalCode = By.id("postCodeInput");
	private final By submit = By.id("checkout-shipping-continue");
	private final By orderSuccess = By.id("confirmation-message");
	private final By orderNumber = By.cssSelector("strong");
	
	public void  fillShippingDetails(String firstname,String lastname,String address,String province,String postcode) {
		
		type(firstName,firstname);
		type(lastName,lastname);
		type(addressInput,address);
		type(provinceInput,province);
		type(postalCode,postcode);
		}
	
	public void clickSubmit() {
		click(submit);
	}
	
	public String orderSuccessMessage() {
		
		return getText(orderSuccess);
		
	}
	
	public String getOrderNumber() {
		
		return getText(orderNumber);
	}
}
