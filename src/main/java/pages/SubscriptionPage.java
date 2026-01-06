package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SubscriptionPage {
	
	WebDriver driver;
    WebDriverWait wait;

    public SubscriptionPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    private By submit=By.id("subscribe");
    private By email=By.id("susbscribe_email");
    private By successMsg = By.xpath("//div[@class='alert-success alert']");
    
    public void subscribe(String emailid) {
    	driver.findElement(email).sendKeys(emailid);
    	driver.findElement(submit).click();
    }
    
    public boolean isSubscriptionSuccessful() {
    	
    	
    	return driver.findElement(successMsg).isDisplayed();
    }
    
    public boolean isDisplayedValidationMsg() {
    	
    	System.out.println("Validation Message: "+driver.findElement(email).getAttribute("validationMessage"));
    	return !driver.findElement(email).getAttribute("validationMessage").isEmpty();
    	
    }

}
