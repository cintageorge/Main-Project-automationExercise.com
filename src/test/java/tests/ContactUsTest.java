package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ContactUsPage;

public class ContactUsTest extends BaseTest {
	
	
	
	@Test
	public void submitContactUsWithValidData() throws InterruptedException {

	    driver.get("https://automationexercise.com/contact_us");

	    ContactUsPage contact = new ContactUsPage(driver);

	    contact.fillForm(
	        "Cinta",
	        "cinta@test.com",
	        "Product Query",
	        "This is a test message"
	    );

	    contact.uploadFile("D:\\Entri Elevate SWT\\Main Project\\Reports\\addToCart.pdf");
	    contact.submitForm();

	    Assert.assertTrue(contact.isSuccessMessageDisplayed(),
	            "Contact form submission failed");
	}


}
