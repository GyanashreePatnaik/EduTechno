package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import io.github.bonigarcia.wdm.WebDriverManager;

public class base {
	WebDriver driver;
	
	@BeforeMethod
	public void EduTechnoWebsite () {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.edutechno.in/login/TEST");	
        
	}
	
	@AfterMethod
	public void TearDown () {
		
		driver.quit();
		
		
	}

}

