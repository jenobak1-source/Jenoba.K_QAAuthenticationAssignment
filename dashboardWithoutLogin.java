package Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class dashboardWithoutLogin {

	public static void main(String[] args) {
		  System.out.println("\nTC05 - Access Dashboard Without Login");

	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        WebDriverWait wait = new WebDriverWait(
	                driver, Duration.ofSeconds(10)
	        );

	       driver.get("https://the-internet.herokuapp.com/secure");

	      wait.until(
	                ExpectedConditions.urlContains("/login")
	        );

	        
	        String currentURL = driver.getCurrentUrl();

	       
	        Assert.assertTrue(
	                currentURL.contains("/login"),
	                "User was not redirected to login page"
	        );
	        WebElement loginPage = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//h2[contains(text(),'Login Page')]")
	                )
	        );

	        Assert.assertTrue(
	                loginPage.isDisplayed(),
	                "Login page not displayed"
	        );

	        System.out.println(
	                "TC05 PASSED - Unauthorized user redirected to login"
	        );

	        
	        driver.quit();
	    }
	}
	        