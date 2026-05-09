package StepDefinitions;

import java.io.IOException;
import java.time.Duration;

import org.testng.Assert;

import PageObjects.CheckOutLC;
import PageObjects.LandingPageLC;
import PageObjects.PageObjectManager;
import Utils.TestContextSetup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CheckOutSD 
{

	TestContextSetup testcontextsetup;
    PageObjectManager pom;
	public CheckOutLC co;
	public CheckOutSD(TestContextSetup  testcontextsetup)
	{
		this.testcontextsetup= testcontextsetup;
		this.co = testcontextsetup.pom.getCheckOutObject(); 
	}
	
	@Then("^User proceeds to checkout and validate the (.+) items in in checkout page$")
	public void user_proceeds_to_checkout_and_validate_the_veg_items_in_in_checkout_page(String name)
	{
		co.chcekOutItems();
		co.getCartProdName();
	}

	@And("Verify user has ability to enter promo code and place the order")
	public void verify_user_has_ability_to_enter_promo_code_and_place_the_order()
	{
		
		Assert.assertTrue(co.verifyPlaceOrder());
		Assert.assertTrue(co.verifyPromo());
	}
}
