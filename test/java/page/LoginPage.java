package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}

	public void setUsername(String usr)
	{
		WebElement user=driver.findElement(By.xpath("//input[@name='username'and@placeholder='Username']"));
		user.clear();
		user.sendKeys(usr);
	}
	
	public void setPassword(String pass)
	{
		WebElement passw=driver.findElement(By.xpath("//input[@name='password'and@placeholder='Password']"));
		passw.clear();
		passw.sendKeys(pass);
	}
	public void setLogin()
	{
		WebElement logbtn=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
		logbtn.click();
	}
	public WebElement checkDashboard()
	{
		WebElement dash=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[1]/span/h6"));
		return dash;
	}
	public String InvalidCredentials()
	{	
		WebElement msg=driver.findElement(By.xpath("//p[text()='Invalid credentials']"));
		String str=msg.getText();
		return str;
		
	}
}
