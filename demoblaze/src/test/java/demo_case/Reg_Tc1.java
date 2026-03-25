package demo_case;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import demo_object.Regpage;

public class Reg_Tc1 extends Basedemo {

	
	
	@Test(enabled=false)
	
	
	public void Reg() throws InterruptedException
	{
		PageFactory.initElements(driver, Regpage.class);
		//Regpage.regpage_verify();
		Regpage.singupbut.click();
		Thread.sleep(1000);
		Regpage.susername.sendKeys(susername);
		Regpage.spassword.sendKeys(spassword);
		Regpage.singup.click();
		Thread.sleep(1000);
		Alert a = driver.switchTo().alert();
		System.out.println(a.getText());
		a.accept();
}
}