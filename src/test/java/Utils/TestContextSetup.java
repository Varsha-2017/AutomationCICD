package Utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import PageObjects.PageObjectManager;

public class TestContextSetup 
{

	public WebDriver driver;
	public String prodLanding, prodOffer;
	public PageObjectManager pom;
	public TestBase tb;
	public GenericUtils gu;
	
	public TestContextSetup() throws IOException
	{
		tb = new TestBase();
		pom = new PageObjectManager(tb.webDriverManager());
		gu = new GenericUtils(tb.webDriverManager());
	}
	
}
