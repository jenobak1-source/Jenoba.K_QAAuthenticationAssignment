package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Authentication {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		 driver.get("https://automationexercise.com");

		 
		 driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();

	        
	        String email = "testuser" + System.currentTimeMillis() + "@gmail.com";

	        
	        driver.findElement(By.name("name"))
	                .sendKeys("Test User");

	        
	        driver.findElement(
	                By.xpath("//input[@data-qa='signup-email']")
	        ).sendKeys(email);

	        
	        driver.findElement(
	                By.xpath("//button[@data-qa='signup-button']")
	        ).click();

	        Thread.sleep(2000);

	        
	        driver.findElement(By.id("id_gender1")).click();

	        
	        driver.findElement(By.id("password"))
	                .sendKeys("Test@12345");

	        
	        Select day = new Select(driver.findElement(By.id("days")));
	        day.selectByValue("10");

	        Select month = new Select(driver.findElement(By.id("months")));
	        month.selectByValue("5");

	        Select year = new Select(driver.findElement(By.id("years")));
	        year.selectByValue("2000");

	        
	        driver.findElement(By.id("newsletter")).click();

	        
	        driver.findElement(By.id("optin")).click();

	        
	        driver.findElement(By.id("first_name"))
	                .sendKeys("Test");

	        driver.findElement(By.id("last_name"))
	                .sendKeys("User");

	        driver.findElement(By.id("company"))
	                .sendKeys("ABC Company");

	        driver.findElement(By.id("address1"))
	                .sendKeys("123 Test Street");

	        driver.findElement(By.id("address2"))
	                .sendKeys("Test Area");

	        
	        Select country =
	                new Select(driver.findElement(By.id("country")));

	        country.selectByVisibleText("India");

	        driver.findElement(By.id("state"))
	                .sendKeys("Karnataka");

	        driver.findElement(By.id("city"))
	                .sendKeys("Bangalore");

	        driver.findElement(By.id("zipcode"))
	                .sendKeys("560001");

	        driver.findElement(By.id("mobile_number"))
	                .sendKeys("9876543210");

	        
	        driver.findElement(
	                By.xpath("//button[contains(text(),'Create Account')]")
	        ).click();

	        Thread.sleep(2000);

	        
	        String pageText = driver.getPageSource();

	        if (pageText.contains("Account Created!")) {
	            System.out.println("TEST PASSED");
	            System.out.println("Account created successfully");
	        } else {
	            System.out.println("TEST FAILED");
	        }

	        driver.quit();
	    }
	}

        