package StepDefinitions;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import Utils.TestContextSetup;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

public class Hooks 
{	
	
	TestContextSetup  testcontextsetup;
	
	public Hooks(TestContextSetup  testcontextsetup )
	{
		this.testcontextsetup = testcontextsetup;
	}
	
	@After
	public void AfterScenario() throws IOException
	{
		testcontextsetup.tb.webDriverManager().close();	
	}
	
	@AfterStep
	public void AddScreenshot(Scenario scenario) throws IOException
	{

		if (scenario.isFailed())
		{
        byte[] screenshot = ((TakesScreenshot) testcontextsetup.driver)
                .getScreenshotAs(OutputType.BYTES);

        scenario.attach(screenshot, "image/png", "FailureScreenshot");
		}

	}

}
