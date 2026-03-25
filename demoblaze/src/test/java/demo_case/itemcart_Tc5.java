package demo_case;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import demo_object.itemcartpage;



public class itemcart_Tc5 extends Basedemo{

	@Test
	
	
	public void itemincart_verify() throws InterruptedException
	{
		PageFactory.initElements(driver, itemcartpage.class);
		
		itemcartpage.itemincart.click();
		Thread.sleep(1000);
		itemcartpage.itemremove.click();
		Thread.sleep(1000);
		//itemcartpage.nokiadelete.click();
		//Reporter.log("Item deleted successfully in cart :");
		Thread.sleep(2500);
		
		
		
	}

}
