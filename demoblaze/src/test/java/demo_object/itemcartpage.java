package demo_object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class itemcartpage {
WebDriver driver;
	
	public itemcartpage(WebDriver driver)
	{
		this.driver = driver;
	}
	
	@FindBy(xpath="//*[@id=\"cartur\"]")
	public static WebElement itemincart;
	
	@FindBy(xpath="//*[@id=\"tbodyid\"]/tr[1]/td[4]/a")
	public static WebElement itemremove;
	
	
	


}
