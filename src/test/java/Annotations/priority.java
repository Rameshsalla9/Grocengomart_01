package Annotations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class priority {

	public static WebDriver driver;
	@BeforeClass
	public void openApplication() {
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/index.php");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	@Test(priority=0)
	public void loginApp() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.id("username")).sendKeys("saisuresh");
		driver.findElement(By.id("password")).sendKeys("Sai@123");
		driver.findElement(By.id("login")).click();
		Thread.sleep(3000);
		driver.navigate().back();
	}
	
	@Test(priority=1)
	public void Register() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='New User Register Here']")).click();
		driver.findElement(By.xpath("//*[@id='username']")).sendKeys("ramesh");
		driver.findElement(By.xpath("//*[@id='password']")).sendKeys("salla123");
		driver.navigate().back();
	}
	
	@AfterClass
	public void closeApp() {
		driver.close();
	}
	
	@Test(priority=-1)
	public void Register1() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='New User Register Here']")).click();
		driver.findElement(By.xpath("//*[@id='username']")).sendKeys("ramesh");
		driver.findElement(By.xpath("//*[@id='password']")).sendKeys("salla");
		driver.navigate().back();
	}

}

