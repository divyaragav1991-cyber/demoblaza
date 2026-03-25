package demo_case;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import demo_object.addtocartpage;
import demo_object.monitor_page;
import demo_object.nextpage;


public class mon_tc8 extends Basedemo {

	@Test
	
	
	public void moni_verify() throws InterruptedException
	{
		
		PageFactory.initElements(driver, monitor_page.class);
		Thread.sleep(1500);
		monitor_page.homepages.click();
		Thread.sleep(1500);
		monitor_page.monitor .click();
		Thread.sleep(1500);
	    monitor_page.applemon.click();
	    PageFactory.initElements(driver, addtocartpage.class);
	    addtocartpage.addcartbutton.click();
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.alertIsPresent());
	    Alert addproduct = driver.switchTo().alert();
	    addproduct.getText();
	    addproduct.accept();
	    Thread.sleep(1500);
	    monitor_page.cartpage.click();
	    PageFactory.initElements(driver, nextpage.class);
	    nextpage.placeorder.click();
	    nextpage.pname.sendKeys("lavanya");;
	    nextpage.pcountry.sendKeys("India");;
	    nextpage.pcity.sendKeys("cbe");
	   nextpage.pcard.sendKeys("78945");
	   nextpage.pmonth.sendKeys("july");
	   nextpage.pyear.sendKeys("2030");
	   nextpage.purchase.click();
		
		
		
	}
}
