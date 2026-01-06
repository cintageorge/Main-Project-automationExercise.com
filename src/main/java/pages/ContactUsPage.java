package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactUsPage {

    WebDriver driver;
    WebDriverWait wait;

    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By name = By.name("name");
    private By email = By.name("email");
    private By subject = By.name("subject");
    private By message = By.id("message");
    private By upload = By.name("upload_file");
    private By submit = By.name("submit");
    private By successMsg = By.xpath("//div[@class='status alert alert-success']");

    public void fillForm(String n, String e, String s, String m) {
        driver.findElement(name).sendKeys(n);
        driver.findElement(email).sendKeys(e);
        driver.findElement(subject).sendKeys(s);
        driver.findElement(message).sendKeys(m);
    }

    public void uploadFile(String filePath) throws InterruptedException {
        driver.findElement(upload).sendKeys(filePath);
        Thread.sleep(2000);
    }

    public void submitForm() throws InterruptedException {
        driver.findElement(submit).click();
        driver.switchTo().alert().accept();
        
        Thread.sleep(2000);
    }

    public boolean isSuccessMessageDisplayed() {
    	String msg=driver.findElement(successMsg).getText();
    	System.out.println(msg);
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(successMsg)
        ).isDisplayed();
    }
}

