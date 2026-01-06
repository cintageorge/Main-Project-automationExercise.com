package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class ProductDetails {
	
	
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
	public ProductDetails(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		js=(JavascriptExecutor)driver;
		
	}

	
	private By allproductsCard= By.xpath("//div[@class=\"single-products\"]");
	
	private By viewProductLink=By.xpath("//a[contains(@href,\"/product_details/\")]");
	
	
	private By itemName=By.xpath("//div[@class=\"product-information\"]/h2");
	private By itemCategory=By.xpath("//div[@class=\"product-information\"]/p");
	private By itemQuantity=By.id("quantity");
	private By itemRate=By.xpath("//div[@class=\"product-information\"]/span/span");
	private By itemAvailability=By.xpath("//div[@class='product-information']//b[text()='Availability:']/parent::p");
	private By itemCondition=By.xpath("//div[@class='product-information']//b[text()='Condition:']/parent::p");
	private By itemBrand=By.xpath("//div[@class='product-information']//b[text()='Brand:']/parent::p");
	private By itemCartButton=By.xpath("//button[@class=\"btn btn-default cart\"]");
	
	private By viewCartLink=By.xpath("//u[text()='View Cart']");
	private By continueShoppingLink=By.xpath("//button[text()='Continue Shopping']");
	private By itemAddedCartMsg=By.xpath("//p[text()='Your product has been added to cart.']");
	private By addedMsg=By.xpath("//div[@class=\"modal-dialog modal-confirm\"]//h4[@class=\"modal-title w-100\"]");
	
	public void openProductDetailsPage() {
		
		List <WebElement> products=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(viewProductLink));
		
		Assert.assertFalse(products.isEmpty(),"No products found on the products page");
		WebElement item=products.get(0);
		
		System.out.println(item.getAttribute("href"));
		js.executeScript("arguments[0].scrollIntoView(true);", item);
		wait.until(ExpectedConditions.elementToBeClickable(item)).click();
		
		
	}
	
	public boolean isdetailsPageOpened() {
		
		return wait.until(ExpectedConditions.urlContains("/product_details/"));
	}
	
	public void prinAallItemsDetails() {
		int quantity=0;
		List<WebElement> allproducts=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allproductsCard));
		for(WebElement items:allproducts) {
			
			
			System.out.println("Details:"+items.getText());
			quantity++;
			
		}
		System.out.println("Total items:"+quantity);
	}
	
	public void getItemsByIndex(int index) {
		
		List<WebElement> allproducts=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allproductsCard));
		Assert.assertTrue(index<allproducts.size(),"invalid index");
		
		List<WebElement> viewProducts =
	            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(viewProductLink));

		
		WebElement productcard=allproducts.get(index);
		WebElement viewProduct = viewProducts.get(index);
		  
		js.executeScript("arguments[0].scrollIntoView(true);", productcard);
		
		//WebElement viewproduct=productcard.findElement(By.xpath("//a[contains(@href,'/product_details/')]"));
		
		wait.until(ExpectedConditions.elementToBeClickable(viewProduct)).click();
		
		WebElement name=wait.until(ExpectedConditions.visibilityOfElementLocated(itemName));
		
		WebElement category=wait.until(ExpectedConditions.visibilityOfElementLocated(itemCategory));
		
		WebElement rate=wait.until(ExpectedConditions.visibilityOfElementLocated(itemRate));
		
		WebElement availability=wait.until(ExpectedConditions.visibilityOfElementLocated(itemAvailability));
		
		WebElement condition=wait.until(ExpectedConditions.visibilityOfElementLocated(itemCondition));
		
		WebElement brand=wait.until(ExpectedConditions.visibilityOfElementLocated(itemBrand));
		
		WebElement cartBtn=wait.until(ExpectedConditions.visibilityOfElementLocated(itemCartButton));
		
		System.out.println("Name: "+name.getText());
		
		System.out.println("Category: "+category.getText());
		
		System.out.println("Rate: "+rate.getText());
		
		System.out.println("availability: "+availability.getText());
		
		System.out.println("condition: "+condition.getText());
		
		System.out.println("brand: "+brand.getText());
		
		Assert.assertTrue(name.isDisplayed(), "Error:Name not displayed");
		
		Assert.assertTrue(category.isDisplayed(), "Error:category not displayed");
		
		Assert.assertTrue(rate.isDisplayed(), "Error:rate not displayed");
		Assert.assertTrue(availability.isDisplayed(), "Error:availability not displayed");
		Assert.assertTrue(condition.isDisplayed(), "Error: condition not displayed");
		Assert.assertTrue(brand.isDisplayed(), "Error: brand not displayed");
		Assert.assertTrue(cartBtn.isDisplayed(), "No add to cart button");
		
		
		driver.navigate().back();
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allproductsCard));
		
	
		
	}
	
	public void setQuantity(int qn) {
		
		WebElement quantityinput=wait.until(ExpectedConditions.visibilityOfElementLocated(itemQuantity));
		quantityinput.clear();
		quantityinput.sendKeys(String.valueOf(qn));
		
	}
	
	public void addToCart() {
		
		 wait.until(ExpectedConditions.elementToBeClickable(itemCartButton)).click();
	}
	
	public boolean isAddtoCartSuccess() {
		
		return wait.until(ExpectedConditions.visibilityOfElementLocated(addedMsg)).isDisplayed();
	}
	
	public void continueShopping() {
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(continueShoppingLink));
	}
	
	public void viewCart() {
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(viewCartLink)).click();
	}
	
	
}
