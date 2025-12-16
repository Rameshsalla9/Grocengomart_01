package Parameterization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parameterisation {
	
	public static WebDriver driver;
	
	public Select sc;
	
	@BeforeSuite
	
	@Parameters({"browsers","url"})
	public void OpenApplication(String br,String url) {
		if(br.equals("chrome")) {
			driver= new ChromeDriver();
		}
			else if(br.equals("edge")) {
				driver=new EdgeDriver();
				
			}
		
		if(br.equals("firefox")) {
			driver =new FirefoxDriver();
			
		}
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		}
	
@Test(priority=1)
public void loginApp() throws InterruptedException {
	Thread.sleep(3000);
	driver.findElement(By.id("username")).sendKeys("saisuresh");
	driver.findElement(By.id("password")).sendKeys("Sai@123");
	driver.findElement(By.id("login")).click();
	Thread.sleep(3000);
	
}
 @Test(priority=2)
public void searchhotel() {
	
  WebElement dplocation=driver.findElement(By.id("location"));
  Select sc=new Select(dplocation);
  sc.selectByIndex(2);
  
  WebElement nofrooms=driver.findElement(By.id("room_nos"));
  Select sc1=new Select(nofrooms);
  sc1.selectByIndex(3);
  
  WebElement datein=driver.findElement(By.id("datepick_in"));
  datein.sendKeys("25/11/2025");
  
  WebElement dateoout=driver.findElement(By.id("datepick_out"));
  dateoout.sendKeys("28/11/2025");
  
  WebElement adultroom=driver.findElement(By.id("adult_room"));
  
  Select sc2=new Select(adultroom);
  sc2.selectByIndex(1);
  
  WebElement search=driver.findElement(By.id("Submit"));
  search.click();

}
 
@AfterSuite
public void close() {
	driver.close();
}

}

	


