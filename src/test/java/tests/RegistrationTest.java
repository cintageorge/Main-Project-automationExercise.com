package tests;



import java.util.LinkedHashMap;
import java.util.Map;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.RegistrationPage;
import utils.ExcelUtilis;

public class RegistrationTest extends BaseTest{
	//WebDriver driver;
	HomePage home;
	RegistrationPage reg;
	String path;
	
  @BeforeMethod
  public void init() {
	
	  home=new HomePage(driver);
	  reg=new RegistrationPage(driver);
	  //path=System.getProperty("user.dir")+"/src/test/resources/TestData/RegistrationTestData.xlsx";
		
	}
	
  @DataProvider(name="registrationData")
  public Object[][] getRegistrationData(){
	  
	  path=System.getProperty("user.dir")+"/src/test/resources/TestData/RegistrationTestData.xlsx";
	  return ExcelUtilis.getSheetData(path,"sheet1");
  }
  
  @DataProvider(name="Blank fields")
  
  public Object[][] getBlankFieldData(){
	  
	  path=System.getProperty("user.dir")+"/src/test/resources/TestData/RegistrationTestData.xlsx";
	  return ExcelUtilis.getSheetData(path,"sheet2");
  }
  
  @DataProvider(name="Existing user")
  public Object[][] getExistingEmailData(){
	  
	 return new Object[][] {
		 {"john","john3@gmail.com"},
		 { "serah","serah@gmail.com"},
		 };
	 }
  
	
  @Test(dataProvider="registrationData")
  public void RegTest (String name,
		  String email,
		  String title,
		  String password,
		  
		  String DOB_Day,
		  String DOB_Month,
		  String DOB_Year,
		  String Newsletter,
		  String SpecialOffers,
		  String firstName,
		  String lastName,
		  String company,
		  String address1,
		  String address2,
		  String country,
		  String state,
		  String city,
		  String zipcode,
		  String mob) {
	  
	  
	  reg.register( name,
			   email,
			   title,
			   password,
			   DOB_Day,
			   DOB_Month,
			   DOB_Year,
			   Newsletter,
			   SpecialOffers,
			   firstName,
			   lastName,
			   company,
			   address1,
			   address2,
			   country,
			   state,
			   city,
			   zipcode,
			   mob);
	  
	  
	  reg.deleteAccount();
	  System.out.println("Valid Registration test successful");
	  
	 
  }
  	  @Test(dataProvider="Existing user")
	  	  public void emailTest(String name,String email) {
			  
		  reg.existingEmailCheck(name,email);
		  System.out.println("Existing user test successful");
		  
	  }
  	  
  	  @Test(dataProvider="Blank fields")
  	  public void fieldsBlank(String name,
  			  String email,
  			  String title,
  			  String password,
  			  
  			  String DOB_Day,
  			  String DOB_Month,
  			  String DOB_Year,
  			  String Newsletter,
  			  String SpecialOffers,
  			  String firstName,
  			  String lastName,
  			  String company,
  			  String address1,
  			  String address2,
  			  String country,
  			  String state,
  			  String city,
  			  String zipcode,
  			  String mob) {
  		  
  		  Map<String,String>errorList=new LinkedHashMap<>();
  		  
  		  try {
  		  
  		 errorList= reg.getMissingFieldErrors(name,
  				   email,
  				   title,
  				   password,
  				   DOB_Day,
  				   DOB_Month,
  				   DOB_Year,
  				   Newsletter,
  				   SpecialOffers,
  				   firstName,
  				   lastName,
  				   company,
  				   address1,
  				   address2,
  				   country,
  				   state,
  				   city,
  				   zipcode,
  				   mob);
  		 
  		errorList.forEach((field, msg) -> 
  		
  		{
  		System.out.println(field + " → " + msg);
  		System.out.println(field+" field validation test successful");
  		});
  		
  		  }
  		  catch(Exception e) {
  			  e.printStackTrace();
  			  
  		  }
  		  
  		
  	 		  
  	  }
  	 
  }



