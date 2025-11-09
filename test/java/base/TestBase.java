package base;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;

public class TestBase {
protected WebDriver driver;	
WebDriverWait wait;
Properties prop;
	public void redProp() throws IOException
	{
		FileReader fle=new FileReader("C:\\Users\\Samitha Fathima\\OneDrive\\Pictures\\Desktop\\SDET\\OrangeHRM\\Day07_CaseStudy\\src\\test\\resources\\config.properties");
		prop=new Properties();
		prop.load(fle);
		
		
	}
	@BeforeTest
	public void setUp() throws IOException {
		redProp();
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(prop.getProperty("url"));
		
	}

}
