package demo_object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class monitor {
	WebDriver driver;
	public monitor(WebDriver driver)
	{
		this.driver = driver;
	}



@FindBy(xpath="//*[@id='contcont']/div/div/div/a[4]")
public static WebElement monitor;

}
