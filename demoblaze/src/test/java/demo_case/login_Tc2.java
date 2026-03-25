package demo_case;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import demo_object.Regpage;
import demo_object.loginpage;

public class login_Tc2 extends Basedemo{
	
	
	@Test(enabled= true)
	
	public void login_verifty() throws InterruptedException
	{
		PageFactory.initElements(driver, Regpage.class);
		PageFactory.initElements(driver, loginpage.class);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		loginpage.loginp.click();
        loginpage.logusername.sendKeys(susername);
        Thread.sleep(1000);
        loginpage.logpassword.sendKeys(spassword);
		
		//Regpage.susername.sendKeys(susername);
		//Regpage.spassword.sendKeys(spassword);
		loginpage.logbutton.click();
	}

	@Test(enabled= false)
	
	public void wrongusername() throws InterruptedException
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		loginpage.logusername.sendKeys(wusername);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		loginpage.logpassword.sendKeys(spassword);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		loginpage.logbutton.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Thread.sleep(2500);
		Alert wname = driver.switchTo().alert();
		wname.getText();
		wname.accept();
		
	}
	
	@Test(enabled=false)
	public void close_verify()
	{
		PageFactory.initElements(driver, loginpage.class);
		loginpage.closebutton.click();
		
	}
	
}
