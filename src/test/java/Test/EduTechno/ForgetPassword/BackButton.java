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

public class BackButton {
	WebDriver driver;
	
	@Test
	public void VerifyTheBackButtonOfResetAdminPage () {
		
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
	num.sendKeys("1234567890");
	
	WebElement send = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit' and normalize-space()='Send OTP']")));
	send.click();
	
	WebElement sucess = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[normalize-space()='Verification OTP sent successfully!']")));
	Assert.assertTrue(sucess.isDisplayed());
	
	WebElement back = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='button' and normalize-space()='Back']")));
	back.click();
	
	WebElement previouspage = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[normalize-space()='Enter your registered mobile number to request OTP.']")));
	Assert.assertTrue(previouspage.isDisplayed());
	
	driver.quit();
		
	
	}

}
