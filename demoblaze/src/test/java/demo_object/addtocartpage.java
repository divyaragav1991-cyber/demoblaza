package demo_object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class addtocartpage {

	WebDriver driver;
	public addtocartpage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	@FindBy (xpath="*//a[@class='btn btn-success btn-lg']")
	public static WebElement cart;
		
	@FindBy (xpath="//*[@id=\"tbodyid\"]/div[2]/div/a")
	public static WebElement addcartbutton;
	
	
	@FindBy (xpath="//*[@id=\"tbodyid\"]/div[5]/div/div/h4/a")
	public static WebElement iphone6;
}
