package Test.EduTechno.Login;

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

public class InvalidPassword_Staff {
	
	WebDriver driver;
	
	@Test
	public void VerifyTheInvalidPasswordOFStaff () {
		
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
	password.sendKeys("gopi");

	WebElement verify = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
	verify.click();

	WebElement warning = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='Invalid credentials.']")));
	Assert.assertTrue(warning.isDisplayed());
	
	driver.quit();
	}

}
