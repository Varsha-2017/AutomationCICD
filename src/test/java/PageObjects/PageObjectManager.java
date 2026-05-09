package PageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager 
{

WebDriver driver ;
LandingPageLC lp;
OfferPageLC op;
PageObjectManager pom;
public CheckOutLC co;
	
	public PageObjectManager(WebDriver driver)
	{
		this.driver= driver;
	}
	
	
	public LandingPageLC getLandingPageObject()
	{
		lp = new LandingPageLC(driver);
		return lp;
	}
	
	public OfferPageLC getOfferPageObject()
	{
		op = new OfferPageLC(driver);
		return op;
	}
	
	public CheckOutLC getCheckOutObject()
	{
		co = new CheckOutLC(driver);
		return co;
	}
	
}
