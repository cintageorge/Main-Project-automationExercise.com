package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaymentPage {
	
	WebDriver driver;
	WebDriverWait wait;
	CheckoutPage check;
	
	
	public PaymentPage(WebDriver driver) {
		
		this.driver=driver;
		wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		check=new CheckoutPage(driver);
		
	}
	
	public By cardName=By.name("name_on_card");
	public By cardNum=By.name("card_number");
	public By cvc=By.name("cvc");
	private By expiryMonth=By.name("expiry_month");
	private By expiryYear=By.name("expiry_year");
	
	private By submit=By.id("submit");
	
	private By continueBtn=By.xpath("//a[@data-qa=\"continue-button\"]");
	
	public void fillPaymentDetails(String cardName,String cardNumber,String cvc,String date_mm,String date_yy) {
		
		
		enterCardName(cardName);
		enterCardNumber(cardNumber);
		enterCVC(cvc);
		enterExpMonth(date_mm);
		enterExpYear(date_yy);
		clickSubmitButton();
		System.out.println("Payment done");
		
			
	}
	
	public void enterCardName(String value) {
		
		driver.findElement(cardName).sendKeys(value);

	}
	
	public void enterCardNumber(String value) {
		
		driver.findElement(cardNum).sendKeys(value);
		
	}
	
	public void enterCVC(String value) {
		
		driver.findElement(cvc).sendKeys(value);
		
	}
	
	public void enterExpMonth(String value) {
		
		driver.findElement(expiryMonth).sendKeys(value);
		
	}
	
	public void enterExpYear(String value) {
		
		driver.findElement(expiryYear).sendKeys(value);
		
	}
	
	public void clickSubmitButton() {
		
		driver.findElement(submit).click();
	}
	
	public boolean isOrderPlaced() {
		
		return wait.until(ExpectedConditions.urlContains("payment_done/"));
	}
	
	public void clickContinue() {
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(continueBtn)).click();
	}
	public void preparePaymentPage() {
	    CheckoutPage checkout = new CheckoutPage(driver);
	    checkout.prepareTillPaymentPage();
	}

	

	public boolean isFieldInvalid(By locator) {
	    return driver.findElement(locator)
	            .getAttribute("validationMessage") != null &&
	           !driver.findElement(locator)
	            .getAttribute("validationMessage").isEmpty();
	}


}
