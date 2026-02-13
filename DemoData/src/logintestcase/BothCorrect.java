package logintestcase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BothCorrect {
	
	WebDriver driver = new ChromeDriver();
	
	@Test
	public void correctUserNameandPassword() {
		
     driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		WebElement Username = driver.findElement(By.name("username"));
		Username.sendKeys("Admin");
		
		WebElement Password = driver.findElement(By.name("password"));
		Password.sendKeys("admin123");
		
		WebElement Login = driver.findElement(By.xpath("//button[@type='submit']"));
		Login.click();
		
	}

}
