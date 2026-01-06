package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductDetails;
import pages.ProductsPage;

public class CheckoutTest extends BaseTest {
	
	CheckoutPage check;
	
	@BeforeMethod
	public void init() {
		
		driver.navigate().to("https://automationexercise.com/login");
		check= new CheckoutPage(driver);
		
	}
	
	@Test
	public void checkoutFormTest() {
		
				
		check.loginToCheckoutFlow();
		System.out.println("Checkout form filled and directed to payement page:"+driver.getCurrentUrl());
		Assert.assertTrue(driver.getCurrentUrl().contains("payment"),"Bug:Incorrect Navigation");
		
	}

}
