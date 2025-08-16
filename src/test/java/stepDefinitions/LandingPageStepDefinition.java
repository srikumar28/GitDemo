package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LandingPageStepDefinition {
	public WebDriver driver;
	public String productName;
	public String offerpageproductName;
	
	@Given("User is on GreenCart Leading page")
	public void user_is_on_green_cart_leading_page() {
	System.setProperty("webdriver.chrome.driver","C:\\Users\\nicsr\\Downloads\\chromedriver\\chromedriver\\chromedriver.exe");
	driver =new ChromeDriver();
	driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	driver.manage().window().maximize();
	}
	
	@When("User searched with shortname {string} and extracted actual name of product")
	public void user_searched_with_shortname_and_extracted_actual_name_of_product(String shortname) throws InterruptedException {
	driver.findElement(By.xpath("//input[@class='search-keyword']")).sendKeys(shortname);
	Thread.sleep(2000);
	productName =driver.findElement(By.xpath("//h4[@class='product-name']")).getText().split("-")[0].trim();
	System.out.println(productName+" is extracted from Home page");
	}
	
	@Then("user searched for shortname {string} in offers page")
	public void user_searched_for_shortname_in_offers_page(String shortName) throws InterruptedException {
    driver.findElement(By.xpath("//a[@class='cart-header-navlink'][1]")).click();
	Thread.sleep(2000);
	switchToOffersPage();
	driver.findElement(By.xpath("//input[@id='search-field']")).sendKeys(shortName);
	Thread.sleep(2000);
	offerpageproductName =driver.findElement(By.xpath("//td[contains(text(),'Tomato')]")).getText();
	System.out.println(offerpageproductName+" is extracted from offerpage product Name");
	}
	
	@Then("validate product name in offers page matches with landing page")
	public void validate_product_name_in_offers_page()
	{
		Assert.assertEquals(offerpageproductName,productName);
		driver.quit();
	}
	
	public void switchToOffersPage() {
		Set<String> s1=driver.getWindowHandles();
		Iterator <String> i1=s1.iterator();
		String parentWindow= i1.next();
		String childWindow=i1.next();
		driver.switchTo().window(childWindow);
	}	

}
	

