package tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.HomePage;
import pages.LoginPage;
import pages.PaymentPage;
import pages.ProductDetails;
import pages.ProductsPage;

public class PaymentTest extends BaseTest {
	
	LoginPage login;
	PaymentPage payment;
	HomePage home;
	CheckoutPage check;
	ProductsPage products;
	ProductDetails pdetails;
	CartPage cart;
	
	@BeforeClass
	public void init() {
		
		login=new LoginPage(driver);
		payment=new PaymentPage(driver);
		home=new HomePage(driver);
		products=new ProductsPage(driver);
		pdetails=new ProductDetails(driver);
		cart=new CartPage(driver);
		check= new CheckoutPage(driver);
		driver.navigate().to("https://automationexercise.com/login");
		login.enterEmail("serah@gmail.com");
		login.enterPassword("serah");
		login.clickLogin();
		
		System.out.println("User logged in");
	}
	
	
	@DataProvider(name = "PaymentData")
	public Object[][] paymentData() {
	    return new Object[][] {

	       // VALID payment data
	        { "John Doe", "4111111111111111", "123", "12", "2028", true },
	        { "Jane Smith", "5555555555554444", "456", "08", "2027", true },

	        
	        // Invalid card number
	       { "John Doe", "123456", "123", "12", "2028", false },

	        // Invalid CVC
	        { "John Doe", "4111111111111111", "1", "12", "2028", false },

	        // Invalid month
	        { "John Doe", "4111111111111111", "123", "13", "2028", false },

	        // Past expiry year
	        { "John Doe", "4111111111111111", "123", "12", "2020", false },

	        // Non-numeric values
	        { "John Doe", "abcd1234", "abc", "MM", "YYYY", false }
	    };
	}


	
	@Test(dataProvider="PaymentData")
	public void paymentPageTest(String cardName,String cardNumber,String cvc,String date_mm,String date_yy,boolean shouldSucceed) {
		
		
		products.navigateToProductsPage();
		products.openFirstProduct();
		System.out.println("Added products to cart");
		
		
		pdetails.addToCart();
		System.out.println("Clicked add to cart and then view cart");
		pdetails.viewCart();
		cart.navigateToCheckoutPage();
		System.out.println("user directed to checkout page");
	
		
		//driver.navigate().to("https://automationexercise.com/products");
		
		check.fillCheckoutForm();
		System.out.println("User on payment page");
		payment.fillPaymentDetails(cardName, cardNumber, cvc, date_mm, date_yy);
		
		boolean orderplaced=payment.isOrderPlaced();
		
		if(shouldSucceed) {
			
			
			
			Assert.assertTrue(orderplaced,"Bug:Order unsuccessful with valid data");
		}
		else {
			
			 Assert.assertFalse(orderplaced,
			            "Bug: Order placed with invalid data");

			    Assert.assertTrue(
			            payment.isFieldInvalid(payment.cardName) ||
			            payment.isFieldInvalid(payment.cardNum) ||
			            payment.isFieldInvalid(payment.cvc),
			            "Bug: No validation message shown for invalid payment input"
			    );		}
		
		payment.clickContinue();
			
		if (home.isLoggedIn()) {
		    wait.until(ExpectedConditions.visibilityOfElementLocated(home.logout)).click();
		}

		
	}
	

}
