package pages;

import java.awt.ItemSelectable;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;

import base.BaseTest;

public class ProductsPage  {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public ProductsPage(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
	private By productsPageLink= By.xpath("//a[@href=\"/products\"]");
	
	private By searchInput=By.name("search");
	private By searchButton=By.id("submit_search");
	
	//category
	private By categoryList=By.xpath("//div[@id=\"accordian\"]//a[@data-toggle=\"collapse\"]");
	private By displayedItems=By.xpath("//div[@class=\"product-image-wrapper\"]");
	
	
	private By women=By.xpath("//a[@data-toggle=\"collapse\" and @href=\"#Women\"]");
	private By men=By.xpath("//a[@data-toggle=\"collapse\" and @href=\"#Men\"]");
	private By kids=By.xpath("//a[@data-toggle=\"collapse\" and @href=\"#Kids\"]");
	
	//brands
	
	private By brandNametrial=By.xpath("//div[@class=\"brands_products\"]");
	private By polo=By.xpath("//a[@href=\"/brand_products/Polo\"]");
	private By hm =By.xpath("//a[@href=\"/brand_products/H&M\"]");
	private By madame=By.xpath("//a[@href=\"/brand_products/Madame\"]");
	private By mastHarbour=By.xpath("//a[@href=\"/brand_products/Mast & Harbour\"]");
	private By babyhug=By.xpath("//a[@href=\"/brand_products/Babyhug\"]");
	private By allenSolly=By.xpath("//a[@href=\"/brand_products/Allen Solly Junior\"]");
	private By kookieKids=By.xpath("//a[@href=\"/brand_products/Kookie Kids\"]");
	private By biba=By.xpath("//a[@href=\"/brand_products/Biba\"]");
	
	private By allProducts=By.xpath("//div[@class=\"features_items\"]");
	
	private By allbrands = By.xpath("//div[@class='brands-name']//li/a");
	private By brandCount=By.xpath("//span[@class=\"pull-right\"]");
	private By allProductsTitle=By.xpath("//h2[text()='All Products']");
	
	private By productCards= By.xpath("//div[@class=\"single-products\"]");
	private By searchedProductTitle=By.xpath("//h2[text()=\"Searched Products\"]");
	
	
	private By viewProductLink=By.xpath("//a[contains(@href,\"/product_details/\")]");
	
	
	public void navigateToProductsPage() {
		
		WebElement productsPageLinkElement =wait.until(ExpectedConditions.visibilityOfElementLocated(productsPageLink));
		productsPageLinkElement.click();
	}
	
	public boolean isAllPRoductsPageDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(allProductsTitle)).isDisplayed();
	}
	
	
	public int getProductCount() {
		try {
		
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productCards)).size();
	}
	catch(Exception e){
		return 0;
		
	}
	}
	
	public void searchProduct(String keyword) {
		WebElement searchbox=wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
		searchbox.clear();
		searchbox.sendKeys(keyword);
		driver.findElement(searchButton).click();
	}
	
	
	public boolean isSearchResultDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(searchedProductTitle)).isDisplayed();
	}
	
	
	
	
	public boolean areProductsDisplayed() {

		List<WebElement > itemsDisplayed=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(displayedItems));
		
		return !itemsDisplayed.isEmpty();
	}
	
	public boolean isNoProductsDisplayed() {

		List<WebElement > itemsDisplayed=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(displayedItems));
		
		 return itemsDisplayed.isEmpty();
	}
	
	
	
	public boolean selectCategoryAndSubCategory(String category, String subCategory) {

	    List<WebElement> catList =
	            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(categoryList));

	    for (WebElement cat : catList) {

	        if (cat.getText().trim().equalsIgnoreCase(category)) {

	            // Always expand category freshly
	            cat.click();
	            System.out.println("Category clicked: " + category);

	            String subCatXpath = String.format(
	                    "//a[normalize-space()='%s']/ancestor::div[contains(@class,'panel')]//div[@class='panel-body']//a[normalize-space()='%s']",
	                    category, subCategory
	            );

	            List<WebElement> subCats = driver.findElements(By.xpath(subCatXpath));

	            for (WebElement sub : subCats) {
	                if (sub.isDisplayed()) {
	                    sub.click();
	                    System.out.println("Sub-category clicked: " + subCategory);
	                    return true;
	                }
	            }
	            return false;   // sub-category not visible → invalid
	        }
	    }
	    return false;           // category not found
	}

		public void brands() {

		    List<WebElement> brands =
		            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allbrands));

		    for (WebElement brand : brands) {

		        String brandName =
		                brand.getAttribute("innerText").replaceAll("\\(\\d+\\)", "").trim();

		        WebElement countSpan = brand.findElement(By.xpath(".//span"));
		        String count = countSpan.getText();

		        System.out.println("Brand: " + brandName + " | Count: " + count);
		    }
		}
				
				
	
		public int selectBrandAndCount(String brandName) {

		    List<WebElement> brands =
		            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allbrands));

		    for (WebElement brand : brands) {

		        // Full text like: "POLO\n(6)"
		        String fullText = brand.getAttribute("innerText");

		        // Extract brand name (remove count)
		        String actualBrandName = fullText.replaceAll("\\(\\d+\\)", "").trim();

		        if (actualBrandName.equalsIgnoreCase(brandName)) {

		            // Extract count "(6)" ➜ "6"
		            String countText = brand.findElement(By.xpath(".//span"))
		                                     .getText()
		                                     .replaceAll("[^0-9]", "");

		            int expectedCount = Integer.parseInt(countText);

		            brand.click();

		            System.out.println(
		                "Clicked Brand: " + actualBrandName +
		                " | Expected Count: " + expectedCount
		            );

		            return expectedCount;
		        }
		    }

		    throw new RuntimeException("Brand not found: " + brandName);
		}

	
	
	public int getDisplayedProductCount() {
		
		List<WebElement > itemsDisplayed=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(displayedItems));
		return itemsDisplayed.size();		
	}
	
	public void openFirstProduct() {
		
		List<WebElement> firstProductLink=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(viewProductLink));
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", firstProductLink.get(0));
		
		firstProductLink.get(0).click();
	}
}
