package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class DuplicateEmailRegistration {

	

	public static void main(String[] args ) {
		WebDriver driver=new ChromeDriver();
		System.out.println("\nTC02 - Duplicate Email Registration");
        driver.get("https://automationexercise.com");
        driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
         driver.findElement(By.name("name")).sendKeys("New User");
 driver.findElement(
                By.xpath("//input[@data-qa='signup-email']")).sendKeys("testuser@gmail.com");
driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();
	}
}


