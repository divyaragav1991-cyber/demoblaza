package demo_object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginpage {

WebDriver driver;
	
	public loginpage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	@FindBy (id="login2")
	public static WebElement loginp;
	@FindBy (xpath="//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")
	public static WebElement logbutton;
	
	@FindBy(id="loginusername")
	public static WebElement logusername;
	@FindBy(id="loginpassword")
	public static WebElement logpassword;
	
    @FindBy(xpath="//*[@class='modal fade show']/div/div/div[3]/button[1]")
    public static WebElement closebutton;
    
}
