package task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class DependsOnMethod {

	public static WebDriver driver;
	@BeforeSuite
	
	@BeforeClass           //Within a Class level
	public void openApplication() {
		driver = new ChromeDriver();
		driver.get("https://www.acesystems.com/customer/account/login/referer/aHR0cHM6Ly93d3cuYWNlc3lzdGVtcy5jb20v/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
		
		@Test(dependsOnMethods= {"openApplication"})
		public void customerloginApp() throws InterruptedException {
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@id='email']")).sendKeys("salla.ramesh11@gmail.com");
			driver.findElement(By.xpath("//input[@name='login[password]']")).sendKeys("Ramesh@123");
			driver.findElement(By.xpath("(//*[@id='send2'])[1]")).click();
			Thread.sleep(3000);
			driver.navigate().back();
		}
			
		
			@Test(dependsOnMethods= {"customerloginApp"})
			public void Register() throws InterruptedException {
				Thread.sleep(3000);
			        driver.findElement(By.xpath("//a[contains(@class, 'create primary')]")).click();
					driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("ramesh");
					driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("salla");
					Thread.sleep(3000);
			}
		         
			
			@AfterClass
			
				public void closeApp() {
				driver.close();
	
	}

}


