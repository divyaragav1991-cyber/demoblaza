package demo_object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class phonepage {
	
WebDriver driver;
	
	public phonepage(WebDriver driver)
	{
		this.driver= driver;
	}
	
	@FindBy (xpath="//*[@id=\"itemc\"]")
	public static WebElement phones;
	@FindBy(xpath="//*[@id=\"tbodyid\"]/div[2]/div/a/img")
	public static WebElement nokialumia;
	
	
}
