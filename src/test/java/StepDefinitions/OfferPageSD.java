package StepDefinitions;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

import PageObjects.LandingPageLC;
import PageObjects.OfferPageLC;
import PageObjects.PageObjectManager;
import Utils.GenericUtils;
import Utils.TestContextSetup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OfferPageSD 
{
	
	TestContextSetup testcontextsetup;
	OfferPageLC op;
	LandingPageLC lp;
	PageObjectManager pom;
	String prodOffer;
	
	public OfferPageSD(TestContextSetup  testcontextsetup)
	{
		this.testcontextsetup= testcontextsetup;
	}
	
	@Then("^User searched same shortname (.+) in offers page to check product exist$")
	public void user_searched_same_shortname_in_offers_page_to_check_product_exist(String ShortName) 
	{	
		switchToOffersPage();

		op = testcontextsetup.pom.getOfferPageObject();
	
		op.searchItem(ShortName);
		testcontextsetup.prodOffer = op.getProductName();
	    System.out.println(testcontextsetup.prodOffer);
	}
	
	public void switchToOffersPage()
	{
		OfferPageLC op = testcontextsetup.pom.getOfferPageObject();
		op.offersPage();
		testcontextsetup.gu.switchIntoChild();
	}
	
	@And("Validate both product name in home page and offers page")
	public void validate_both_product_name_in_home_page_and_offers_page()
	{
		Assert.assertEquals(testcontextsetup.prodOffer, testcontextsetup.prodLanding);
		System.out.println("Both are same");
	}

}
