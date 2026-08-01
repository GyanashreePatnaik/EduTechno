package Test.EduTechno.LogOut;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LogoutButtonTeacher {
	WebDriver driver;
	
	@Test
	public void VerifyTheLogoutButtonTeacher () {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.edutechno.in/login/TEST");	
		
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	WebElement teacher = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(normalize-space(), 'Teacher')]")));
	teacher.click();
	
	WebElement mobile = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter Registered Mobile Number']")));
	mobile.sendKeys("8080254698");
	
	WebElement verify = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
	verify.click();
	
	WebElement code= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@value='123456']")));
	Assert.assertTrue(code.isDisplayed());
	
	WebElement signin = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit' and normalize-space()='Verify & Sign In']")));
	signin.click();
	
	WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[normalize-space()='Test School']")));
	heading.isDisplayed();
	
	wait.until(ExpectedConditions.invisibilityOfElementLocated(
	        By.xpath("//div[contains(@style,'z-index: 99999')]")));
	
	WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(normalize-space(),'Logout Session')]")));
	logout.click();
	
	driver.quit();
	
	}

}
