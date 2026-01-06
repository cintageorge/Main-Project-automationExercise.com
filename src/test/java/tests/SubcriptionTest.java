package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.SubscriptionPage;

public class SubcriptionTest extends BaseTest{
	
	@DataProvider(name="Sub data")
	public Object[][] subcriptionData(){
		return new Object[][] {
			{"serah@gmail.com",true},
			{"test@",false},
			{"@gmail.com",false}
		};
	}
	
	@Test(dataProvider="Sub data")
	public void validEmailSubscription(String email,boolean valid) {

	    driver.get("https://automationexercise.com/");

	    SubscriptionPage sub = new SubscriptionPage(driver);

	    sub.subscribe(email);
	    if(valid) {
	    	
	    
	    	Assert.assertTrue(sub.isSubscriptionSuccessful(),
	            "Subscription failed with valid email");
	    }else {
	    	
	    	Assert.assertTrue(sub.isDisplayedValidationMsg(),
		            "Bug: Subscribed with invalid email format");
	    }
	}

}
