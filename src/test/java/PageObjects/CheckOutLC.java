package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutLC 
{

	WebDriver driver;
	
	public CheckOutLC(WebDriver driver)
	{
		this.driver=driver;
	}
	
	By cart = By.xpath("//img[@alt='Cart']");
	By checkout = By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]");
	By promobutton = By.cssSelector("button.promoBtn");
	By placeOrder = By.xpath("//button[contains(text(),'Place Order')]");
	By cartProd = By.cssSelector("p.product-name");
	
	
	public  void chcekOutItems()
	{
		driver.findElement(cart).click();
		driver.findElement(checkout).click();
	}

	public boolean verifyPromo()
	{
		return driver.findElement(promobutton).isDisplayed();
	}
	
	public boolean verifyPlaceOrder()
	{
		return 	driver.findElement(placeOrder).isDisplayed();
	}
	
	public String getCartProdName()
	{
		return driver.findElement(cartProd).getText().split("-")[0].trim();
	}
}
