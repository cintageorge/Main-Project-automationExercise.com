package pages;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {
	
	
	WebDriver driver;
	WebDriverWait wait;
	CartPage cart;
	LoginPage login;
	ProductsPage products;
	ProductDetails pdetails;
	
	public CheckoutPage(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		cart=new CartPage(driver);
		login=new LoginPage(driver);
		products=new ProductsPage(driver);
		pdetails=new ProductDetails(driver);
	}
	
	
	
	private By registerLoginLink=By.xpath("//a[@href=\"/login\"]//u[text()='Register / Login']");
	private By continueOnCart=By.xpath("//button[@class=\"btn btn-success close-checkout-modal btn-block\"]");
	private By textArea=By.xpath("//textarea[@class=\"form-control\"]");
	private By placeOrder=By.xpath("//a[@href=\"/payment\"]");
	
	
	public void fillCheckoutForm() {
		//cart.navigateToCheckoutPage();
		driver.findElement(textArea).sendKeys("This is a sample");
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		WebElement placeOrderBtn=wait.until(ExpectedConditions.visibilityOfElementLocated(placeOrder));
		js.executeScript("arguments[0].scrollIntoView(true);", placeOrderBtn);
		placeOrderBtn.click();
	}
	
	public void loginToCheckoutFlow() {
		login.enterEmail("serah@gmail.com");
		login.enterPassword("serah");
		login.clickLogin();
		
		System.out.println("User logged in");
		
		products.navigateToProductsPage();
		products.openFirstProduct();
		System.out.println("Added products to cart");
		
		
		pdetails.addToCart();
		System.out.println("Clicked add to cart and then view cart");
		pdetails.viewCart();
		cart.navigateToCheckoutPage();
		System.out.println("user directed to checkout page");
	
		
		//driver.navigate().to("https://automationexercise.com/products");
		
		fillCheckoutForm();
	}
	
	public void prepareTillPaymentPage() {

	    // Navigate to products
	    driver.navigate().to("https://automationexercise.com/products");

	    // Open first product
	    products.openFirstProduct();

	    // Add to cart
	    pdetails.addToCart();

	    // View cart
	    pdetails.viewCart();

	    // Proceed to checkout
	    cart.navigateToCheckoutPage();

	    // Enter comment
	    wait.until(ExpectedConditions.visibilityOfElementLocated(textArea))
	        .sendKeys("Proceeding to payment");

	    // Click Place Order
	    WebElement placeOrderBtn =
	        wait.until(ExpectedConditions.elementToBeClickable(placeOrder));

	    ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].scrollIntoView(true);", placeOrderBtn);

	    placeOrderBtn.click();

	    // Assertion: Payment page reached
	    wait.until(ExpectedConditions.urlContains("/payment"));
	}

	

}
