package demo_case;


import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import demo_object.purchase_page;

public class pau_tc7 extends Basedemo{
	@Test
	
	public void pur_verify() throws InterruptedException
	{
		PageFactory.initElements(driver, purchase_page.class);
		//purchase_page.purmeg_Verify();
		purchase_page.okbutton .click();
		purchase_page.closebutton.click();
		Thread.sleep(2500);
		
	}

}
