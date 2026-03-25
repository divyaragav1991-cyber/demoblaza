package demo_case;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

public class Basedemo {

	public static WebDriver  driver;
	public String susername = "xyzxyz29121";
	public String spassword = "3212";
	public String url ="https://demoblaze.com/index.html";
	
	public String wusername = "xys";
	public String wpassword = "3212";
	
	
	
	@BeforeSuite
	@Parameters("browser")
	
	public void lunch(String browsername)
	{
		if(browsername.equalsIgnoreCase("edge"))
		{
			driver = new EdgeDriver();
		}
		else if (browsername.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
		}
		else
		{
			System.out.println("Invalid browser selection");
		}
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
	}
	
//	@AfterMethod
//	
//	public void capturefailed(ITestResult result)
//	{
//	if(ITestResult.FAILURE == result.getStatus())
//	{
//		try
//	{
//	     takeScreenshot(result.getName());		
//	}
//		catch(IOException e)
//		{
//			e.printStackTrace();
//		}
//	}
//	}
//	
//	public void takeScreenshot(String testName) throws IOException 
//	{
//		//convert webdriver object to TakesScreenshot interface
//		TakesScreenshot screenshot = ((TakesScreenshot)driver);
//		//call ScreenshotAs method to capture image file
//		File src = screenshot.getScreenshotAs(OutputType.FILE);
//		File scrpath= new File("." +"//Screenshots//"+testName+".png");
//		//copy image file to destination
//		FileHandler.copy(src, scrpath);
//		
//	}
	@AfterSuite
	
	public void terminate()
	{
		driver.quit();
	}
}
