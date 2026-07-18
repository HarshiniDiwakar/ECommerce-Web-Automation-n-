package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		
		super(driver);
	
	}
	private final By signInButton = By.id("signin");
	private final By usernameDropDown = By.id("username");
	private final By passwordDropDown = By.id("password");
	private final By loginButton = By.id("login-btn");
	private final By logoutButton = By.xpath("//span[text()=\"Logout\"]");
	private final By errorMessage = By.className("api-error");
	
	public void clickSignIn() {
		
		 if (driver.findElements(signInButton).size() > 0) {

		        click(signInButton);

		    }
	}
	
	public void selectUserName(String username) {
		
		click(usernameDropDown);
	  click(By.xpath("//div[text()='" + username + "']"));

	}
	
    public void selectPassword(String password) {
		
		click(passwordDropDown);
	  click(By.xpath("//div[text()='" + password + "']"));

	}

    public void clickLogin() {
	     click(loginButton);
}
    
    public void login(String username,String password){

               clickSignIn();
               
               if (!username.isBlank()) {
                   selectUserName(username);
               }

               if (!password.isBlank()) {
                   selectPassword(password);
               }

                 clickLogin();

}

    public void logout(){

        click(logoutButton);

}
    
    public String getErrorMessage(){

        return getText(errorMessage);

    }
    public String getCurrentUrl() {
    	wait.waitForUrl("signin=true");

        return driver.getCurrentUrl();
    }

    public boolean isLoggedIn() {

    	 try {

    	        wait.waitForVisibility(logoutButton);

    	        return true;

    	    } catch (TimeoutException e) {

    	        return false;

    	    }

    }
}
