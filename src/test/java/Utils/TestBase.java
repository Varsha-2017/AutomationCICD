package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class TestBase 
{

	public  WebDriver driver ;
	
	public WebDriver webDriverManager() throws IOException
	{ 
		FileInputStream fis = new FileInputStream
				  (System.getProperty("user.dir")+"/src/test/resources/global.properties"); 
		Properties prop = new Properties();
		prop.load(fis);
		String browserproperties = prop.getProperty("browser");
		String url = prop.getProperty("QAurl");
		String browserMVN = System.getProperty("browser");
		
		String browser = browserMVN != null ? browserMVN : browserproperties;
		
		if(driver == null)
		{ 
			if ("chrome".equals(browser)) 
			{
		
				String projectPath = System.getProperty("user.dir");
				System.setProperty("webdriver.chrome.driver", projectPath+"/src/test/resources/Drivers/chromedriver.exe");
		//	WebDriverManager.chromedriver().setup();
			
				driver = new ChromeDriver();
			}
			else if("edge".equals(browser)) 
			{
				String projectPath = System.getProperty("user.dir");
				System.setProperty("webdriver.edge.driver", projectPath+"/src/test/resources/Drivers/msedgedriver.exe");
				driver = new EdgeDriver();
			}
			driver.get(url);
		}
		return driver;
	}
}
