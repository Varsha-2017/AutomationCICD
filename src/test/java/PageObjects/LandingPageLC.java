package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPageLC 
{
	WebDriver driver ;
	
	public LandingPageLC(WebDriver driver)
	{
		this.driver =driver;
	}
	
	By search =By.xpath("//input[contains(@class ,'search-keyword')]");
	By lpProductName = By.cssSelector("h4.product-name");
	By offerPage = By.linkText("Top Deals");
	By additems = By.cssSelector("a.increment");
	By addToCartButton = By.xpath("//button[contains(text(),'ADD TO CART')]");
	
	public void searchItem(String name)
	{
		driver.findElement(search).sendKeys(name);
	}
	
	public String getProdutName()
	{
		return driver.findElement(lpProductName).getText();
	}

	public void offersPage() 
	{
		driver.findElement(offerPage).click();	
	}
	
	public void AddToCartPage()
	{
		driver.findElement(addToCartButton).click();
		
	}
	public void incrementProd(int quantity)
	{
		int i = quantity;
		while(i>0)
		{
			driver.findElement(additems).click();
			i--;
		}
		
	}
}
