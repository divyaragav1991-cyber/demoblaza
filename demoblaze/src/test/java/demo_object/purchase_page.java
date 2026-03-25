package demo_object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class purchase_page {

	
	WebDriver driver;
	
	public purchase_page(WebDriver driver)
	{
		this.driver = driver;
	}
	
	@FindBy(xpath="/html/body/div[10]/h2")
	public static WebElement purmeg;
	
	@FindBy (xpath="//*[@id=\"orderModal\"]/div/div/div[3]/button[1]")
	public static WebElement closebutton;
	@FindBy(xpath="/html/body/div[10]/div[7]/div/button")
	public static WebElement okbutton;
	
	
	public static void purmeg_Verify()
	{
		String act = purmeg.getText();
		String exp = "Thank you for your purchase!";
		Assert.assertEquals(act, exp);
	}
}
