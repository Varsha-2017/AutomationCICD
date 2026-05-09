package StepDefinitions;

import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

import PageObjects.LandingPageLC;
import PageObjects.PageObjectManager;
import Utils.TestContextSetup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LandingPageSD 
{
	
	
    TestContextSetup testcontextsetup;
    PageObjectManager pom;
    LandingPageLC lp ;
	
	public LandingPageSD(TestContextSetup  testcontextsetup)
	{
		this.testcontextsetup= testcontextsetup;
		this.lp = testcontextsetup.pom.getLandingPageObject();
	}
	
	@Given("User on Greenkart landing page")
	public void user_on_greenkart_landing_page() throws IOException 
	{
		testcontextsetup.driver = testcontextsetup.tb.webDriverManager();
		testcontextsetup.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@When("^User searched with product Shortname (.+) and extracted actual name of the product$")
	public void user_searched_with_product_shortname_and_extracted_actual_name_of_the_product(String ShortName) throws InterruptedException 
	{
		lp.searchItem(ShortName);
		Thread.sleep(3000);
		testcontextsetup.prodLanding = lp.getProdutName().split("-")[0].trim();
		System.out.println(testcontextsetup.prodLanding + " this product name  extracted from home page");
	}
	
	@And("Added {string} items of the selected product to cart")
	public void added_items_of_the_selected_product_to_cart(String quantity)
	{
	    lp.incrementProd(Integer.parseInt(quantity));
	    lp.AddToCartPage();
	}

}







