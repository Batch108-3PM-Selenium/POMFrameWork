package BasePack;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;

public class BaseClass {
	public static WebDriver driver;
 
  @BeforeMethod
  public void openbrowser() {
		System.setProperty("webdriver.chrome.driver", "C:\\ApiProject\\Batch108_3PM_OrangeHRM\\MyBrowser\\chromedriver.exe");
	  	driver = new ChromeDriver();
	  	driver.manage().window().maximize();
  }

  
  @AfterClass
  public void closebrowser() throws InterruptedException {
	  Thread.sleep(3000);
	  driver.quit();
	  
  }

}
