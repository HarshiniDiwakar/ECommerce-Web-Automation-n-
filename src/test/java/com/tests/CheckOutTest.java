package com.tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.base.BaseTest;
import com.pages.CartPage;
import com.pages.CheckOutPage;
import com.pages.LoginPage;
import com.pages.ProductPage;

public class CheckOutTest extends BaseTest {
	LoginPage loginpage;
    ProductPage productPage;
   CartPage cartPage;
   CheckOutPage checkoutPage;
   
	  
	  @BeforeMethod
		public void setUpPage() {
			 loginpage = new LoginPage(driver);
			 productPage = new ProductPage(driver);
			 cartPage = new CartPage(driver);
			 checkoutPage = new CheckOutPage(driver);
			 loginpage.login("demouser", "testingisfun99");
			 
	  }
	  

			 
   
   @Test(priority =1)
  public void testorderPlacingProcess() {
	   productPage.addProductToCart("Pixel 3");
	   cartPage.checkOut();
	   checkoutPage.fillShippingDetails("harshini","tester","No.2,1st lane","TamilNadu","600001");
	  checkoutPage.clickSubmit();
	  Assert.assertEquals(checkoutPage.orderSuccessMessage(),"Your Order has been successfully placed.");
	  System.out.println(checkoutPage.orderSuccessMessage());
	  String orderNumber =checkoutPage.getOrderNumber();
	  Assert.assertEquals(orderNumber,orderNumber);
	  System.out.println("Your order number is"+" "+orderNumber);
  }
   
   @Test(priority =2)
   public void testInvalidOrderPlacingProcess() {
	       
	      productPage.openCart();
	      Assert.assertTrue(cartPage.isContinueShoppingDisplayed());
	      }
}
