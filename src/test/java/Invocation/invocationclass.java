package Invocation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.*;

public class invocationclass {
	
	public static WebDriver driver;
	@BeforeSuite
	@Parameters({"browser","url"})
	public void OpenApplication(String br,String url) {
		if(br.equals("chrome")) {
			driver =new ChromeDriver();
		}
			else if (br.equals("firefox")) {
				driver =new FirefoxDriver();
				
				driver.get(url);
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			}
				
			}
				@Test(invocationCount=5)
				public void loginApp() throws InterruptedException {
					Thread.sleep(3000);
					driver.findElement(By.id("username")).sendKeys("saisuresh");
					driver.findElement(By.id("password")).sendKeys("Sai@123");
					driver.findElement(By.id("login")).click();
					Thread.sleep(3000);
					
					driver.findElement(By.xpath("//*[text()='Logout']")).click();
					driver.findElement(By.xpath("//*[text()='Click here to login again']")).click();
					
				}
			
		}
		

	


