package demo_object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class nextpage {
WebDriver driver;
	
	public nextpage(WebDriver driver)
	{
		this.driver = driver;
	}
	
	
	@FindBy (xpath="//*[@id='page-wrapper']/div/div[2]/button")
	public static WebElement placeorder;
	
	@FindBy(id="totalm")
	public static WebElement totalprice;
	
	@FindBy(id="name")
	public static WebElement pname;
	
	@FindBy(id="country")
	public static WebElement pcountry;
	
	@FindBy(id="city")
	public static WebElement pcity;
	
	@FindBy(id="card")
	public static WebElement pcard;
	
	@FindBy(id="month")
	public static WebElement pmonth;
	
	@FindBy(id="year")
	public static WebElement pyear;
	
	@FindBy(xpath="//*[@id=\"orderModal\"]/div/div/div[3]/button[2]")
	public static WebElement purchase;
	
	
	
	
	public static void totalprice_verify()
	{
		String act = totalprice.getText();
		String exp = "Total";
		Assert.assertEquals(act, exp);
	}
}
