package testcases;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.TestBase;
import page.HomePage;
import page.LoginPage;
import utility.ExcelUtility;

public class LoginTest extends TestBase {
	
	LoginPage obj;
	HomePage hpg;
	
	@BeforeClass
	
	public void objinit()
	{
		obj=new LoginPage(driver);
		hpg=new HomePage(driver);
	}
	
	@Test
	public void tc001() throws IOException
	{
		obj.setUsername(ExcelUtility.readExcel(0, 0));
		obj.setPassword(ExcelUtility.readExcel(0, 1));
		obj.setLogin();
		WebElement db=obj.checkDashboard();
		Assert.assertTrue(db.isDisplayed());
		
	}
	
	@Test
	public void tc002()
	{
	hpg.AssignLeave();
	hpg.AssignText("Doaa");
	hpg.selectType();
	hpg.LogOut();
	}
	
	@Test
	public void tc003() throws IOException
	{
		obj.setUsername(ExcelUtility.readExcel(1, 0));
		obj.setPassword(ExcelUtility.readExcel(1, 1));
		obj.setLogin();
		String msg=obj.InvalidCredentials();
		Assert.assertEquals(msg,"Invalid credentials");
	}
}
