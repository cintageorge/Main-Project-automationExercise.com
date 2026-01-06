package tests;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.ProductsPage;

public class ProductsTest extends BaseTest{
	
	HomePage home;
	ProductsPage products;
	WebDriverWait wait;
	
	
	@BeforeMethod
	public void init() {
		home=new HomePage(driver);
		products=new ProductsPage(driver);
		wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		products.navigateToProductsPage();
		
	}
	
	@DataProvider(name="Search Data")
	public Object[][] searchData(){
		return new Object[][]{
				{"kids tshirt",true},
				{"tshirt",true},
				{"tops",true},
				{"xyznotexist",false},
				{"kids",true},
				{"dresses",true}
		};
	}
	
	@DataProvider(name="Category name")
	public Object[][] categoryData(){
		return new Object[][] {
			// WOMEN
	        { "Women", "Dress", true },
	        { "Women", "Tops", true },
	        { "Women", "Saree", true },

	        // MEN
	        { "Men", "Tshirts", true },
	        { "Men", "Jeans", true },

	        // KIDS
	        { "Kids", "Dress", true },
	        { "Kids", "Tops & Shirts", true },
	        
	        
			};

			
		}
	@DataProvider(name = "Brand Data")
	public Object[][] brandData() {
	    return new Object[][] {
	        { "Polo" },
	        { "H&M" },
	        { "Madame" },
	        { "Babyhug" },
	        { "Allen Solly Junior" },
	        { "Kookie Kids" },
	        { "Biba" }
	    };
	}
	@BeforeMethod
	public void resetProductsPage() {
	    driver.get("https://automationexercise.com/products");
	}

	
	
	@Test(priority=1)
	public void isProductsPageDisplayed() {
		
		boolean isLoaded=false;
		isLoaded=products.isAllPRoductsPageDisplayed();
		Assert.assertTrue(isLoaded,"Products Page not displayed");
		
	}
	
	@Test(dataProvider="Search Data")
	public void searchTest(String value,boolean expected) {
		
		products.searchProduct(value);
		int searchCount=products.getProductCount();
		System.out.println("Searched Keyword: "+value+" Items displayed "+searchCount);
		
		
		if(expected) {
			Assert.assertTrue(searchCount>0,"Bug:Expecting the search result to be non empty but returned 0 values");
		}
		else {
			Assert.assertEquals(searchCount,0);
		}
			
		
	}
	
	@Test(dataProvider = "Category name")
	public void categoryTest(String category, String subCategory, boolean isvalid) {

	    boolean selectionResult =
	            products.selectCategoryAndSubCategory(category, subCategory);

	    if (isvalid) {
	        Assert.assertTrue(selectionResult,
	                "Valid category-subcategory selection failed");

	        Assert.assertTrue(products.areProductsDisplayed(),
	                "Products should be displayed for valid category");
	    } else {
	        Assert.assertFalse(selectionResult,
	                "Invalid category-subcategory selection should fail");

	        Assert.assertTrue(products.isNoProductsDisplayed(),
	                "No products should be displayed for invalid category");
	    }
	}
	
	@Test(dataProvider="Brand Data")
	public void filterTest(String brandName) {
		int expectedCount = products.selectBrandAndCount(brandName);
	    int actualCount = products.getDisplayedProductCount();

	    //System.out.println("Expected count: " + expectedCount);
	    System.out.println("Actual count: " + actualCount);

	    Assert.assertEquals(
	            actualCount,
	            expectedCount,
	            "Product count mismatch for brand: " + brandName
	    );
		
		
	}
	


}
