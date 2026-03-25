package demo_object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class Regpage {
	WebDriver driver;
	
	public Regpage(WebDriver driver)
	{
		this.driver = driver;
	}
	@FindBy(id="sign-username")
	public static WebElement susername;
	@FindBy(id="sign-password")
	public static WebElement spassword;
	@FindBy(xpath="//*[@id=\"signInModal\"]/div/div/div[3]/button[2]")
	public static WebElement singup;	
	@FindBy(xpath="//*[@id=\"signin2\"]")
	public static WebElement singupbut;
	@FindBy (xpath="//*[@id=\"nava\"]")
	public static WebElement product;


	public static void regpage_verify()
	{
		String act = product.getText();
		String expt ="PRODUCT STORE";
		Assert.assertEquals(act, expt, "not in login page");
		
	}


}
