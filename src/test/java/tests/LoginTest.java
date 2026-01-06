package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;
import utils.ExcelUtilis;

public class LoginTest extends BaseTest {
	
	
	LoginPage login;
	HomePage home;

	
	@BeforeMethod
	
	public void init() {
		
		login= new LoginPage(driver);
		home=new HomePage(driver);
		
	}
	
	@DataProvider
	public Object[][] LoginData(){
		
		return new Object[][] {
				{"serah@gmail.com","serah","valid"},
				{"abc@g.com","ahghd","invalid"},
				
				
		};
	}
	
	@DataProvider(name="Login Data")
	public Object[][] LoginTestData(){
		
		String path=System.getProperty("user.dir")+"/src/test/resources/testData/AutomationExercise TestData.xlsx";
		return ExcelUtilis.getSheetData(path,"sheet3");
	}
	
	@Test(dataProvider="Login Data")
	public void loginTest(String email,String password,String expected) {
		
		driver.findElement(home.signupBtn).click();;
		//System.out.println("Navigated to page:"+driver.getCurrentUrl());
		
		
		login.enterEmail(email);
		login.enterPassword(password);
		
		
		
		switch(expected.toLowerCase()) {
		
		case "valid":Assert.assertTrue(home.isLoggedIn(),"Valid credentials but log in test failed");
					WebElement logoutElement=wait.until(ExpectedConditions.visibilityOfElementLocated(home.logout));
					logoutElement.click();
					break;
			
		case "invalid":	
		case "invalid_format":
						
		case "browser_validation_email":
		case "browser_validation_password":
		case "browser_validation_both":boolean errorShown=login.isErrorDisplayed();
			Assert.assertTrue(errorShown, "Expected error/validation not shown");
		    break;
										
		default	:Assert.fail("Invalid expected value: "+expected);								
		}
		
		
	}
	
	
	
	

}
