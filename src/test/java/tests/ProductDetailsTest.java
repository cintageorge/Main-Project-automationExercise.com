package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ProductDetails;
public class ProductDetailsTest extends BaseTest{
	
	ProductDetails pdetails;
	
	
	
	@BeforeMethod
	public void init() {
		
		pdetails= new ProductDetails(driver);
		driver.get("https://automationexercise.com/products");
		
	}
	
	@Test
	public void viewDetailsTest() {
		
		pdetails.openProductDetailsPage();
		
		Assert.assertTrue(pdetails.isdetailsPageOpened(),"Product details page did not open");
		
		
	}
	@Test
	public void items() {
		pdetails.prinAallItemsDetails();
	}
	
	@Test
	public void getDetails() {
		
		int totalItems=34;
		for(int i=0;i<totalItems;i++) {
			pdetails.getItemsByIndex(i);
		}
	}

}
