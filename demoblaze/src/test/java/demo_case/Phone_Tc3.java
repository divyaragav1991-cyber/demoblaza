package demo_case;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import demo_object.phonepage;

public class Phone_Tc3 extends Basedemo{
@Test

	
	public void phone_verify() throws InterruptedException
	{
		PageFactory.initElements(driver, phonepage.class);
		driver.navigate().refresh();
		phonepage.phones.click();
		driver.navigate().refresh();
		Thread.sleep(2000);
		phonepage.nokialumia.click();
	}
}
