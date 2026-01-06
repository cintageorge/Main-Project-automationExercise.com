package base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import utils.ConfigReader;




public class BaseTest {
	
	protected WebDriver driver;
	protected WebDriverWait wait; 
	
	
	@BeforeClass
	public void setUp() {
		
	ConfigReader.init();
	
	String browser=ConfigReader.getProperty("browser");
	String url=ConfigReader.getProperty("url");
	
	 if(browser.equalsIgnoreCase("chrome")) {
		 ChromeOptions options = new ChromeOptions();

		 options.addArguments("--disable-popup-blocking");
		 options.addArguments("--disable-notifications");
		 options.addArguments("--disable-ads");
		 options.addArguments("--disable-infobars");
		 options.addArguments("--disable-gpu");
		 options.addArguments("--blink-settings=imagesEnabled=false");  // stop images loading
		 options.addArguments("--disable-features=InterestCohort");
		 options.addArguments("--disable-blink-features=AutomationControlled");
		 Map<String, Object> prefs = new HashMap<>();
		 prefs.put("credentials_enable_service", false);
		 prefs.put("profile.password_manager_enabled", false);
		 prefs.put("profile.password_manager_leak_detection", false);
		 options.addArguments("--disable-features=PasswordLeakDetection");


		 options.setExperimentalOption("prefs", prefs);

		 driver = new ChromeDriver(options);

	 }
	 
	 driver.manage().window().maximize();
	 driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(25));
	 driver.get(url);
	 
	 wait= new WebDriverWait (driver,Duration.ofSeconds(10));
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}

}
