package task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class priority {
	
	public static WebDriver driver;
	@BeforeSuite
	
	public void openapplication() {
		
		driver=new ChromeDriver();
		driver.get("https://www.acesystems.com/customer/account/login/referer/aHR0cHM6Ly93d3cuYWNlc3lzdGVtcy5jb20v/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	
	}
	@Test(priority=0)
	public void customerloginApp() throws InterruptedException {
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("salla.ramesh11@gmail.com");
		driver.findElement(By.xpath("//input[@name='login[password]']")).sendKeys("Ramesh@123");
		driver.findElement(By.xpath("(//*[@id='send2'])[1]")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(3000);
		
	}
	@Test(priority=1)
	public void Register() throws InterruptedException {
		Thread.sleep(3000);
		 driver.findElement(By.xpath("//a[contains(@class, 'create primary')]")).click();
			driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("ramesh");
			driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("salla");
			Thread.sleep(3000);
	}

    @AfterSuite
   public void closeApp() {
	driver.close();
}
}

