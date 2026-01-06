package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriver driver;
	WebDriverWait wait;

	
	private By Lemail=By.xpath("//input[@data-qa=\"login-email\"]");
	private By Lpassword=By.xpath("//input[@data-qa=\"login-password\"]");
	
	private By loginBtn=By.xpath("//button[@data-qa=\"login-button\"]");
	
	private By errorMessage=By.xpath("//p[text()='Your email or password is incorrect!']");
	
	public LoginPage(WebDriver driver) {
		
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
	public void enterEmail(String value) {
	    WebElement emailElement = wait.until(ExpectedConditions.visibilityOfElementLocated(Lemail));
	    emailElement.clear();
	    if (value != null && !value.trim().isEmpty()) {
	        emailElement.sendKeys(value);
	    }
	}

	public void enterPassword(String value) {
	    WebElement passwordElement = wait.until(ExpectedConditions.visibilityOfElementLocated(Lpassword));
	    passwordElement.clear();
	    if (value != null && !value.trim().isEmpty()) {
	        passwordElement.sendKeys(value);
	    }
	}

	
	public void clickLogin() {
		
		WebElement loginBtnElement=wait.until(ExpectedConditions.visibilityOfElementLocated(loginBtn));
		loginBtnElement.click();
	}
	
	public boolean isErrorDisplayed() {

	    clickLogin(); // trigger validation

	    WebElement emailElement = driver.findElement(Lemail);
	    WebElement passwordElement = driver.findElement(Lpassword);

	    String emailValidation = emailElement.getAttribute("validationMessage");
	    if (emailValidation != null && !emailValidation.isEmpty()) {
	        System.out.println("Email validation → " + emailValidation);
	        return true;
	    }

	    String passwordValidation = passwordElement.getAttribute("validationMessage");
	    if (passwordValidation != null && !passwordValidation.isEmpty()) {
	        System.out.println("Password validation → " + passwordValidation);
	        return true;
	    }

	    try {
	        WebElement errorElement =
	            wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
	        System.out.println("App error → " + errorElement.getText());
	        return true;
	    } catch (Exception e) {
	        return false;
	    }
	}

	
}
