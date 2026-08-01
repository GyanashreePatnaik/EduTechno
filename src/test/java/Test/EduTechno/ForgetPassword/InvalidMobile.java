package Test.EduTechno.ForgetPassword;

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

public class InvalidMobile {
	WebDriver driver;
	
	@Test
	public void VerifyTheInvalidMobileNumberOfFogetPasswordPage () {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.edutechno.in/login/TEST");	
		
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	WebElement mobile = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='admin@school.com']")));
	mobile.click();
	
	WebElement forget = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='button' and normalize-space()='Forgot Password?']")));
	forget.click();
	
	WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[normalize-space()='Reset Admin Password']")));
	heading.isDisplayed();
	
	WebElement num = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter Registered Mobile']")));
	num.sendKeys("1234344");
	
	WebElement send = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit' and normalize-space()='Send OTP']")));
	send.click();
	
	WebElement warning = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[normalize-space()='School admin with this phone number not found in this school']")));
	Assert.assertTrue(warning.isDisplayed());
	
	driver.quit();
	
	}

}
