package POMTestPack;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import BasePack.BaseClass;

public class POMTestCases extends BaseClass{
  @Test
  public void TestCases() {
	  Scripting S = PageFactory.initElements(driver, Scripting.class);
	  S.HomePage();
	  S.PIMPage();
	  
  }
}
