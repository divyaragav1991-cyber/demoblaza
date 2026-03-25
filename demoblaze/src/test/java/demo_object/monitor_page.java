package demo_object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class monitor_page {
	WebDriver driver;
	public monitor_page(WebDriver driver)
	{
		this.driver = driver;
	}

@FindBy(xpath="//*[@id=\"navbarExample\"]/ul/li[1]/a")
public static WebElement homepages;


@FindBy(xpath="/html/body/div[5]/div/div[1]/div/a[4]")
public static WebElement monitor;


@FindBy(xpath="//*[@id=\'tbodyid\']/div[1]/div/div/h4/a")
public static WebElement applemon;

@FindBy(xpath="/html/body/nav/div/div/ul/li[4]/a")
public static WebElement cartpage;

}
