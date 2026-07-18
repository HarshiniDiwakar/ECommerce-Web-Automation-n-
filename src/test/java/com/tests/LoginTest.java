package com.tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import com.base.BaseTest;
import com.pages.LoginPage;

import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

import javax.security.auth.callback.PasswordCallback;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class LoginTest extends BaseTest {
	private LoginPage loginpage;
	
	@BeforeMethod
	public void setUpPage() {
		 loginpage = new LoginPage(driver);
	
  }
	
    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return new Object[][] {

                {"demouser", "testingisfun99", "Valid"},

                {"locked_user", "testingisfun99", "InValid"},

                {"", "testingisfun99", "EmptyUsername"},
                
                {"demouser","","EmptyPassword"}

               
};
    }
        
        @Test(dataProvider = "loginData")
        public void verifyLogin(String username,String password,String expectedResult) {

            loginpage.login(username, password);

            switch (expectedResult) {

            case "Valid":
            	AssertJUnit.assertEquals(loginpage.getCurrentUrl(), "https://bstackdemo.com/?signin=true");

                System.out.println("Valid Login Successful");

                break;

            case "InValid":


                String actualError = loginpage.getErrorMessage();

                System.out.println("====================================");
                System.out.println("Invalid Login Message : " + actualError);
                System.out.println("====================================");

                AssertJUnit.assertEquals( actualError, "Your account has been locked.");

                break;
               

            case "EmptyUsername":          

            	   String ErrorMessage = loginpage.getErrorMessage();

                   System.out.println("====================================");
                   System.out.println("EmptyUsername Login Message : " + ErrorMessage);
                   System.out.println("====================================");

                   AssertJUnit.assertEquals( ErrorMessage, "Invalid Username");

                   break;

            case "EmptyPassword":

            	String ErrorPass = loginpage.getErrorMessage();

                System.out.println("====================================");
                System.out.println("EmptyUsername Login Message : " + ErrorPass);
                System.out.println("====================================");

                AssertJUnit.assertEquals( ErrorPass, "Invalid Password");

                break;

            default:

                AssertJUnit.fail("Unknown Expected Result");

            }}
            
            @AfterMethod
            public void cleanUp() {

                if (loginpage.isLoggedIn()) {

                    loginpage.logout();

                } else {

                    driver.navigate().refresh();

                }
	

}}


