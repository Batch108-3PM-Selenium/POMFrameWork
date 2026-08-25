package POMTestPack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class Scripting extends POMTestCases{
	
	@FindBy (xpath = "//input[@type='text']") WebElement UN;
	@FindBy (xpath = "//input[@type='password']") WebElement PWD;
	@FindBy (xpath = "//input[@type='Submit']") WebElement LOG;
	
	public void HomePage() {
		  driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		  UN.sendKeys("selenium");
		  PWD.sendKeys("cypress");
		  LOG.click();
	 }
	
	//@FindBy (xpath = "//li[@id='pim']") WebElement PIM;  //before 20 aug
	@FindBy (xpath = "//li[@id='addingpim']") WebElement PIM;  //change update from sprint 52
	@FindBy (xpath = "//span[text()='Add Employee']") WebElement ADDE;
		
	public void PIMPage() {
		 Actions A = new Actions(driver);
		 A.moveToElement(PIM).perform();
		 ADDE.click();
	 }

}
