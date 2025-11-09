package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.TestBase;

public class HomePage extends TestBase{
	
	WebDriver driver;
	WebDriverWait wait;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
        wait=new WebDriverWait(this.driver,Duration.ofSeconds(10));
	}
	
	public void LogOut() {
		WebElement drop=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")));
		drop.click();
		
		WebElement lgot=wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Logout")));
		lgot.click();
		
		
	}
	public void AssignLeave()
	{
		WebElement leave=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[3]/a/span"));
		leave.click();
		WebElement assign=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[7]/a"));
		assign.click();
	}
	
	public void AssignText(String ename)
	{
		WebElement empname=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div/div/div[2]/div/div/input"));
		empname.sendKeys(ename);
	}
	
	public void selectType()
	{

		WebElement leaveType = driver.findElement(By.xpath("//label[text()='Leave Type']/../following-sibling::div//div[@class='oxd-select-text-input']"));
	        leaveType.click();

	    WebElement leaveOption = driver.findElement(By.xpath("//div[@role='option']//span[text()='CAN - Personal']"));
	        leaveOption.click();

//		Select lt=new Select(driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[1]/div/div[2]/div/div/div[2]/i")));
//		lt.selectByVisibleText(ltype);
	}
}
