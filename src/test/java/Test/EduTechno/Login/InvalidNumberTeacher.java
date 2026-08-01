package Test.EduTechno.Login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class InvalidNumberTeacher {
	
	WebDriver driver;
	
	@Test(dataProvider="InvalidNum")
	public void VerifyLoginWithInvalidPasswordOFTeacher ( String InvalidNum , String scenario ) {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.edutechno.in/login/TEST");	
		
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	WebElement teacher = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(normalize-space(), 'Teacher')]")));
	teacher.click();
	
	WebElement mobile = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter Registered Mobile Number']")));
	mobile.sendKeys(InvalidNum);
	
	WebElement verify = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
	verify.click();
	
	WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[normalize-space()='Authentication Error']")));
	Assert.assertTrue(error.isDisplayed());
	
	WebElement errormsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[normalize-space()='Teacher with this phone number not found in this school']")));
	errormsg.isDisplayed();
	
	WebElement Ok = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(normalize-space(), 'OK')]")));
	Ok.click();
	
	driver.quit();
	
	}

	@DataProvider(name ="InvalidNum")
	public Object [][] invalidInput (){
		return new Object [][] {
			{"57788457883" , "11 digit number"},
			{"134588" , "less than 10 digit"},
			{"8889499322" , "wrong number"},
			{"0000000000" , "0 digit number"}
		};
		
		
	}
}
