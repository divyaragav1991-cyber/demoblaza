package demo_case;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import demo_object.nextpage;

public class hom_tc6 extends Basedemo{
	
	@Test
	
	public void page_verify() throws InterruptedException
	{
		PageFactory.initElements(driver, nextpage.class);
	Thread.sleep(1000);
		nextpage.placeorder.click();
		//nextpage.totalprice_verify();
		nextpage.pname.sendKeys("divya");
		nextpage.pcountry.sendKeys("India");
		nextpage.pcity.sendKeys("coimbatore");
		nextpage.pcard.sendKeys("78945");
		nextpage.pmonth.sendKeys("May");
		nextpage.pyear .sendKeys("2035");
		nextpage.purchase.click();
		
	}

}
