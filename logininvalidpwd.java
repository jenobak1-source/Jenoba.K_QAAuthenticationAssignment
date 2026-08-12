package Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class logininvalidpwd {

	public static void main(String[] args) {
		System.out.println("\nTC04 - Login With Invalid Password");
        WebDriver driver=new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));
        driver.get("https://automationexercise.com");
        driver.findElement( By.xpath("//a[contains(text(),'Signup / Login')]")).click();
 driver.findElement(
                By.xpath("//input[@data-qa='login-email']")).sendKeys("testuser1786465391429@gmail.com");
driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("WrongPassword123");
driver.findElement(
        By.xpath("//button[@data-qa='login-button']")).click();



WebElement errorMessage = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Your email or password is incorrect!')]")));


Assert.assertTrue(
        errorMessage.isDisplayed(),
        "Invalid password error not displayed"
);


System.out.println(
        "TC04 PASSED - Invalid password correctly rejected"
);
}
	}


