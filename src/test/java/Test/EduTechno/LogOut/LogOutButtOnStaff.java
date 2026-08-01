package Test.EduTechno.LogOut;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LogOutButtOnStaff {
	WebDriver driver;
	
	@Test
	public void VerifyLogOutButtonOfStaff () {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.edutechno.in/login/TEST");	
		
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	WebElement staff = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Staff Portal']")));
	staff.click();

	WebElement userid = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='staff@school.com']")));
	userid.sendKeys("gopi@gmail.com");

	WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']")));
	password.sendKeys("gopitester");

	WebElement verify = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
	verify.click();

	WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[normalize-space()='Test School']")));
	heading.isDisplayed();
	
	wait.until(ExpectedConditions.invisibilityOfElementLocated(
	        By.xpath("//div[contains(@style,'z-index: 99999')]")));
	
	WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(normalize-space(),'Logout Session')]")));
	logout.click();


	driver.quit();

	}
}
