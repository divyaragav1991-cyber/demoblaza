package demo_case;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import demo_object.addtocartpage;

public class cart_Tc4 extends Basedemo {

	@Test
	
	public void cart_verify() throws InterruptedException
	{
		PageFactory.initElements(driver, addtocartpage.class);
	//	addtocartpage.cart.click();
		addtocartpage.addcartbutton.click(); 
		Thread.sleep(1500);
	    Alert acart = driver.switchTo().alert();
		System.out.println(acart.getText());
		acart.accept();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.navigate().back();
		driver.navigate().back();
		driver.navigate().refresh();
		
	    addtocartpage.iphone6.click();
        addtocartpage.addcartbutton.click();
        Thread.sleep(1000);
		
		Alert acart1 = driver.switchTo().alert();
		System.out.println(acart1.getText());
		acart1.accept();
		
	}		
		
}
