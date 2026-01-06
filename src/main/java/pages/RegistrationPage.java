package pages;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class RegistrationPage {
	
	WebDriver driver;
	WebDriverWait wait;
	HomePage home;
	
	
	public RegistrationPage(WebDriver driver) {
		
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		home= new HomePage(driver);
		
	}
	
	  // Step 1 fields on login/signup page
	public By name=By.name("name");
	public By email=By.xpath("//input[@data-qa=\"signup-email\"]");
	public By signUp=By.xpath("//button[text()='Signup']");
	

    // Step 2: Account Information
	public By mr=By.id("uniform-id_gender1");
	public By mrs=By.id("uniform-id_gender2");
	
	public By password=By.id("password");
	
	public By days=By.id("days");
	public By month=By.id("months");
	public By year=By.id("years");
	
	public By newsletter=By.id("newsletter");
	public By optin=By.id("optin");
	

    // Step 2: Account Information
	public By firstName=By.id("first_name");
	public By lastName=By.id("last_name");
	public By company=By.id("company");
	public By address1=By.id("address1");
	public By address2=By.id("address2");
	public By country=By.id("country");
	public By state=By.id("state");
	public By city=By.id("city");
	public By zipcode=By.id("zipcode");
	public By mobile_number=By.id("mobile_number");
	
	public By createAccount=By.xpath("//button[text()='Create Account']");
	
	public By cont=By.xpath("//a[text()='Continue']");
	
	public By logout=By.xpath("//a[@href=\"/logout\"]");
	
	public By delete=By.xpath("//a[@href=\"/delete_account\"]");
	
	public By errorMsg=By.xpath("//p[text()=\"Email Address already exist!\"]");
	
	public void register(String username,
			  String useremail,
			  String usertitle,
			  String userpassword,
			  String userDOB_Day,
			  String userDOB_Month,
			  String userDOB_Year,
			  String userNewsletter,
			  String userSpecialOffers,
			  String userfirstName,
			  String userlastName,
			  String usercompany,
			  String useraddress1,
			  String useraddress2,
			  String usercountry,
			  String userstate,
			  String usercity,
			  String userzipcode,
			  String usermob) {
		
			regPage1(username,useremail);
			
			 driver.findElement(signUp).click();
			regPage2( usertitle,userpassword, userDOB_Day, userDOB_Month, userDOB_Year, userNewsletter,
					userSpecialOffers,  userfirstName,  userlastName, usercompany, useraddress1, useraddress2,
					usercountry, userstate, usercity,  userzipcode, usermob);
		
		  /*WebElement clickSignupBtn=wait.until(ExpectedConditions.visibilityOfElementLocated(home.signupBtn));
		  clickSignupBtn.click();
		  
		  //first page
		  WebElement nameField=wait.until(ExpectedConditions.visibilityOfElementLocated(name));
		  nameField.sendKeys(username);
		  
		  WebElement emailField=wait.until(ExpectedConditions.visibilityOfElementLocated(email));
		  emailField.sendKeys(useremail);
		  
		  driver.findElement(signUp).click();*/
		  
		 
	}
		  
		  public void deleteAccount() {
		  
		  driver.findElement(createAccount).click();
		  
		  WebElement contField=wait.until(ExpectedConditions.visibilityOfElementLocated(cont));
		  contField.click();
		  
		  WebElement deleteField=wait.until(ExpectedConditions.visibilityOfElementLocated(delete));
		  deleteField.click();
		  
		  
		  
	}
		  public void regPage1(String username,String useremail) {
			  
			  WebElement clickSignupBtn=wait.until(ExpectedConditions.visibilityOfElementLocated(home.signupBtn));
			  clickSignupBtn.click();
			  
			  //first page
			  WebElement nameField=wait.until(ExpectedConditions.visibilityOfElementLocated(name));
			  nameField.sendKeys(username);
			  
			  WebElement emailField=wait.until(ExpectedConditions.visibilityOfElementLocated(email));
			  emailField.sendKeys(useremail);
			  
			 
			  
			  
		  }
		  
		  public void regPage2(String usertitle,
				  String userpassword,
				  String userDOB_Day,
				  String userDOB_Month,
				  String userDOB_Year,
				  String userNewsletter,
				  String userSpecialOffers,
				  String userfirstName,
				  String userlastName,
				  String usercompany,
				  String useraddress1,
				  String useraddress2,
				  String usercountry,
				  String userstate,
				  String usercity,
				  String userzipcode,
				  String usermob) {
			  
			  wait.until(ExpectedConditions.visibilityOfElementLocated(mr));
			  
			  //second page 
			  if(usertitle.equalsIgnoreCase("Mr")) {
				  driver.findElement(mr).click();
			  }
			  else {
				  driver.findElement(mrs).click();
			  }
			  
			  
			  WebElement passwordField=wait.until(ExpectedConditions.visibilityOfElementLocated(password));
			  passwordField.sendKeys(userpassword);
			  
			  WebElement daysField=driver.findElement(days);
			  WebElement monthsField=driver.findElement(month);
			  WebElement yearField=driver.findElement(year);
			  
			  Select dob= new Select(daysField);
			  dob.selectByVisibleText(userDOB_Day);
			  
			  dob=new Select(monthsField);
			  dob.selectByVisibleText(userDOB_Month);
			  
			  dob=new Select(yearField);
			  dob.selectByVisibleText(userDOB_Year);
			  
			  WebElement userfirstNameField=wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));
			  userfirstNameField.sendKeys(userfirstName);
			 
			  WebElement userlastNameField=wait.until(ExpectedConditions.visibilityOfElementLocated(lastName));
			  userlastNameField.sendKeys(userlastName);
			  
			  WebElement usercompanyField=wait.until(ExpectedConditions.visibilityOfElementLocated(company));
			  usercompanyField.sendKeys(usercompany);
			  
			  WebElement useraddress1Field=wait.until(ExpectedConditions.visibilityOfElementLocated(address1));
			  useraddress1Field.sendKeys(useraddress1);
			  
			  WebElement useraddress2Field=wait.until(ExpectedConditions.visibilityOfElementLocated(address2));
			  useraddress2Field.sendKeys(useraddress2);
			  
			  
			  WebElement usercountryField=wait.until(ExpectedConditions.visibilityOfElementLocated(country));
			  Select countryVar=new Select(usercountryField);
			  countryVar.selectByVisibleText(usercountry);
			  
			  WebElement userstateField=wait.until(ExpectedConditions.visibilityOfElementLocated(state));
			  userstateField.sendKeys(userstate);
			  
			  WebElement usercityField=wait.until(ExpectedConditions.visibilityOfElementLocated(city));
			  usercityField.sendKeys(usercity);
			  
			  WebElement userzipcodeField=wait.until(ExpectedConditions.visibilityOfElementLocated(zipcode));
			  userzipcodeField.sendKeys(userzipcode);
			  
			  WebElement usermobField=wait.until(ExpectedConditions.visibilityOfElementLocated(mobile_number));
			  usermobField.sendKeys(usermob);
			  
			  
			  
		  }
		  
		  public void existingEmailCheck(String username,String useremail) {
			  
			  regPage1(username,useremail);
			  
			  driver.findElement(signUp).click();
			  
			  WebElement errorMsgElement=wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg));
			  
			  Assert.assertTrue(errorMsgElement.isDisplayed(), "Email Address already exist! error message is not displayed");
			  
			  
		  }
		  
		  public Map<String,String> getMissingFieldErrors(String username,
			  String useremail,
			  String usertitle,
			  String userpassword,
			  String userDOB_Day,
			  String userDOB_Month,
			  String userDOB_Year,
			  String userNewsletter,
			  String userSpecialOffers,
			  String userfirstName,
			  String userlastName,
			  String usercompany,
			  String useraddress1,
			  String useraddress2,
			  String usercountry,
			  String userstate,
			  String usercity,
			  String userzipcode,
			  String usermob) throws InterruptedException {
			  
			  
			  Map<String,String> errors= new  LinkedHashMap<>();
			  			  		  
			  regPage1(username,useremail);
			  
			  
			 	
			    
			    // check page 1 validations
			    checkField(username, driver.findElement(name), "Name", errors);
			    checkField(useremail, driver.findElement(email), "Email", errors);
			    
			    WebElement signUpElement=wait.until(ExpectedConditions.visibilityOfElementLocated(signUp))	;    
			 	signUpElement.click();
			    Thread.sleep(1000);
			    
			    if (!errors.isEmpty()) {
			        return errors;   // STOP here
			    }
			    
			  regPage2( usertitle,userpassword, userDOB_Day, userDOB_Month, userDOB_Year, userNewsletter,
						userSpecialOffers,  userfirstName,  userlastName, usercompany, useraddress1, useraddress2,
						usercountry, userstate, usercity,  userzipcode, usermob);
			  
			  
			  Thread.sleep(1000);
			// mandatory fields of page 2
			    checkField(userpassword, driver.findElement(password), "Password", errors);
			    checkField(userfirstName, driver.findElement(firstName), "First Name", errors);
			    checkField(userlastName, driver.findElement(lastName), "Last Name", errors);
			    checkField(useraddress1, driver.findElement(address1), "Address Line 1", errors);
			    checkField(usercountry, driver.findElement(country), "Country", errors);
				   
			    checkField(userstate, driver.findElement(state), "State", errors);
			    checkField(usercity, driver.findElement(city), "City", errors);
			    checkField(userzipcode, driver.findElement(zipcode), "Zipcode", errors);
			    checkField(usermob, driver.findElement(mobile_number), "Mobile Number", errors);
			    driver.findElement(createAccount).click();
			  
			  return errors;
			  
		  }
		  public void checkField(String value,WebElement element,String fieldName ,Map<String,String> errors) {
			  
			  if(value==null || value.trim().isEmpty()) {
				  String err=element.getAttribute("validationMessage");
				  
				  if(err!=null && !err.trim().isEmpty()) {
					  errors.put(fieldName,err);
				  }
			  }
		  
		  
		  }

	
			
}
