package Test.EduTechno.Login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


public class EmptyFieldsAdmin {
	WebDriver driver;
	
	@Test
     public void VerifyLoginWithEmptyFields () {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.edutechno.in/login/TEST");	
		
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	WebElement userid = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='admin@school.com']")));
	userid.sendKeys("");
	
	WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']")));
	password.sendKeys("");
	
	WebElement verify = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
	verify.click();
	
	String msg = userid.getAttribute("validationMessage");
	System.out.println(msg);
	
	driver.quit();
	
		
	}

}
