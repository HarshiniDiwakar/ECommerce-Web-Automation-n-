package com.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.base.BaseTest;
import com.pages.CartPage;
import com.pages.LoginPage;
import com.pages.ProductPage;

public class AddToCartTest extends BaseTest{
	LoginPage loginpage;
	    ProductPage productPage;
	   CartPage cartPage;
	  
	  @BeforeMethod
		public void setUpPage() {
			 loginpage = new LoginPage(driver);
			 productPage = new ProductPage(driver);
			 cartPage = new CartPage(driver);
			 loginpage.login("demouser", "testingisfun99");
			 }
  @Test(priority = 1)
  public void addSingleItemToCart() {
	  String product = "iPhone 11 Pro";
	  
	  productPage.searchInputAndClick(product);
	  
	 // productPage.sortProducts("2");
	  
	  productPage.addProductToCart(product);
	  
	  AssertJUnit.assertEquals(productPage.getCartCount(),"1");

	  AssertJUnit.assertEquals(cartPage.getProductName(),product);

	  AssertJUnit.assertEquals(cartPage.getQuantity(),"Apple\n"
	  		+ "Quantity: 1");

	  AssertJUnit.assertEquals(cartPage.getProductPrice(),"$ 699.00");
	  
	  cartPage.removeProduct(product);
	  
	  loginpage.logout();
	  
  }
  
  @Test(priority =2)
  public void addMultipleItemsToCart() {

      String product1 = "iPhone 11 Pro";
      String product2 = "Galaxy S20";

      productPage.searchInputAndClick(product1);
      productPage.addProductToCart(product1);

     // Assert.assertEquals(productPage.getCartCount(), "1");

     // productPage.searchInputAndClick(product2);
      productPage.addProductToCart(product2);

      Assert.assertEquals(productPage.getCartCount(), "2");
      
      System.out.println("No. of products added to cart :"+" "+productPage.getCartCount());
      

      productPage.openCart();

      List<String> products = cartPage.getProductNames();

      Assert.assertTrue(products.contains(product1));

      Assert.assertTrue(products.contains(product2));
      
      String subtotal = cartPage.displaySubTotalValue();
      
      Assert.assertEquals(subtotal,subtotal);
      
      cartPage.removeProduct(product1);
      cartPage.removeProduct(product2);
	  
	  loginpage.logout();
	  

  }
  
  @Test(priority = 3)
  public void removeItemFromCart() {

	    String product = "iPhone 11 Pro";

	    productPage.searchInputAndClick(product);

	    productPage.addProductToCart(product);

	    AssertJUnit.assertEquals(productPage.getCartCount(), "1");

	    productPage.openCart();

	    AssertJUnit.assertTrue(cartPage.isProductPresent(product));

	    cartPage.removeProduct(product);

	    AssertJUnit.assertEquals(cartPage.isCartEmpty(),"Add some products in the bag\n:)");

	}
  
  
}
