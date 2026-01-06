package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
	
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
	public CartPage(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		js=(JavascriptExecutor)driver;

	}
	
	private By cartRows=By.xpath("//tr[contains(@id,\"product-\")]");
	private By cartPrice=By.xpath(".//td[@class='cart_price']");
	private By cartQuantity=By.xpath(".//td[@class='cart_quantity']");
	private By cartTotal=By.xpath(".//td[@class='cart_total']");
	
	private By clrBtn=By.xpath("//a[@class=\"cart_quantity_delete\"]");
	
	private By proceedToCheckout=By.xpath("//a[@class=\"btn btn-default check_out\"]");
	
	
	public int getQuantity() {
		
		WebElement quantityElement=wait.until(ExpectedConditions.visibilityOfElementLocated(cartQuantity));
		
		int quantity=Integer.parseInt(quantityElement.getText());
		return quantity;
	}
	
	public int getPrice() {
		
		return Integer.parseInt(wait.until(ExpectedConditions.visibilityOfElementLocated(cartPrice)).getText().replaceAll("[^0-9]", ""));
	}
	
	public int getTotal() {
		
		return Integer.parseInt(wait.until(ExpectedConditions.visibilityOfElementLocated(cartTotal)).getText().replaceAll("[^0-9]", ""));
		
	}
	
	public void clearCart() {
		
		List<WebElement> clrItems=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(clrBtn));
		
		for(WebElement clr:clrItems) {
			
			clr.click();
			wait.until(ExpectedConditions.stalenessOf(clr));
		}
		
	}
	
	public void navigateToCheckoutPage() {
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(proceedToCheckout)).click();
		
	}
}
