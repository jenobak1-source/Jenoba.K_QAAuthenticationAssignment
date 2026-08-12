package Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class successfullyLogin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		System.out.println("\nTC03 - Successful Login");
		driver.manage().window().maximize(); 
		driver.get("https://automationexercise.com"); 
		WebDriverWait wait = new WebDriverWait( driver, Duration.ofSeconds(10) ); 
	wait.until( ExpectedConditions.elementToBeClickable( By.xpath("//a[contains(text(),'Signup / Login')]") ) ).click(); 
		 WebElement emailField = wait.until( ExpectedConditions.visibilityOfElementLocated( 
				 By.xpath("//input[@data-qa='login-email']") ) ); 
		 Assert.assertTrue( emailField.isDisplayed(), "Login page not displayed" ); 
		 emailField.sendKeys("testuser1786465391429@gmail.com"); 
		 driver.findElement( By.xpath("//input[@data-qa='login-password']") ).sendKeys("Test@12345"); 
	  wait.until( ExpectedConditions.elementToBeClickable( By.xpath("//button[@data-qa='login-button']") ) ).click(); 
	  WebElement loggedIn = wait.until( ExpectedConditions.visibilityOfElementLocated( By.xpath("//a[contains(text(),'Logged in as')]") ) );
	  Assert.assertTrue( loggedIn.isDisplayed(), "Login failed" ); 
	  System.out.println( "TC03 PASSED - Login successful" ); 
	  driver.quit(); 
	  }
	}