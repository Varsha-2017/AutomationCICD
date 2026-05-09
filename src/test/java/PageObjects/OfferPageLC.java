package PageObjects;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OfferPageLC 
{
	
	WebDriver driver ;
	
	public OfferPageLC(WebDriver driver)
	{
		this.driver =driver;
	}
	
	By offerPage = By.linkText("Top Deals");
	By search = By.id("search-field");
	By opProductName = By.xpath("//table/tbody/tr/td[1]");
	
	public void searchItem(String name)
	{
		driver.findElement(search).sendKeys(name);
	}
	
	public String getProductName()
	{
	   return driver.findElement(opProductName).getText();

	}
	
	public void offersPage()
	{
		driver.findElement(offerPage).click();
	}
	
	
}
