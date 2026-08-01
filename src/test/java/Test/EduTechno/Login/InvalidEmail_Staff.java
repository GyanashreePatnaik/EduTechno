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

public class InvalidEmail_Staff {
	protected WebDriver driver;
	
	@Test
	public void VerifyTheInvalidEmailOfStaffLogin () {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.edutechno.in/login/TEST");	
		
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	WebElement staff = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Staff Portal']")));
	staff.click();

	WebElement userid = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='staff@school.com']")));
	userid.sendKeys("gopi@gmam");

	WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']")));
	password.sendKeys("gopitester");

	WebElement verify = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
	verify.click();

	WebElement warning = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='No staff account found with this email in your school.']")));
	Assert.assertTrue(warning.isDisplayed());
	
	driver.quit();

	}

}
