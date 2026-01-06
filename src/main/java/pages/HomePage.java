package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	
	WebDriver driver;
	WebDriverWait wait;
	LoginPage login;
	public HomePage(WebDriver driver) {
		
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		login= new LoginPage(driver);
	}
	
	public By signupBtn=By.xpath("//a[@href=\"/login\"]");
	
	public By LoggedInAs=By.xpath("//a[contains(text(),' Logged in as ')]");
	
	public By logout=By.xpath("//a[@href=\"/logout\"]");
	
	public boolean isLoggedIn() {
		
		try {
			login.clickLogin();
			WebDriverWait shortWait=new WebDriverWait(driver,Duration.ofSeconds(3));
			WebElement LoggedInAsElement=shortWait.until(ExpectedConditions.visibilityOfElementLocated(LoggedInAs));		
			System.out.println("User "+LoggedInAsElement.getText());
			return LoggedInAsElement.isDisplayed();
		}
		catch(Exception e) {
			return false;
		}
		
	}
	
	public void logout()
	{
		wait.until(ExpectedConditions.visibilityOfElementLocated(logout)).click();
	}

}
