package Assertions;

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
import org.testng.asserts.SoftAssert;

public class assertion {
	
	public static WebDriver driver;
	public Select sc;
	@BeforeSuite
	@Parameters({"browser","url"})
	public void OpenApplication(String br,String URL) {
		if(br.equals("chrome")) {
			driver = new ChromeDriver();
		}
		else if(br.equals("edge")) {
			driver = new EdgeDriver();
		}
		else if(br.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		
		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@Test(priority=1)
	public void verifyLogin() throws InterruptedException {
		Thread.sleep(3000);
		String Act = driver.getTitle();
//		String Exp = "Adactin.com - Hotel Reservation System";
		String Exp = "Adactin.com - Hotel Reservation System";
		
		SoftAssert ss = new SoftAssert();
		if(Exp.equals(Act)) {
			ss.assertTrue(true);
			System.out.println("TestCases is passed!");
		}
		else {
			ss.assertTrue(false);
			System.out.println("TestCases is failed");
		}
	}
	
	
	@Test(priority=2)
	public void loginApp() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.id("username")).sendKeys("saisuresh");
		driver.findElement(By.id("password")).sendKeys("Sai@123");
		driver.findElement(By.id("login")).click();
//		Thread.sleep(3000);
//		driver.navigate().back();
	}
	
	@Test(priority=3)
	public void SearchHotel() {
		
		WebElement drploaction = driver.findElement(By.id("location"));
		sc = new Select(drploaction);
		sc.selectByIndex(2);
		
		
		WebElement noOfRooms = driver.findElement(By.id("room_nos"));
		sc = new Select(noOfRooms);
		sc.selectByIndex(3);
		
		WebElement DateIn = driver.findElement(By.id("datepick_in"));
		DateIn.sendKeys("24/11/2025");
		
		WebElement Checkout = driver.findElement(By.id("datepick_out"));
		Checkout.sendKeys("28/11/2025");
		
		WebElement AdultRoom = driver.findElement(By.id("adult_room"));
		sc = new Select(AdultRoom);
		sc.selectByIndex(2);
		
		WebElement search = driver.findElement(By.id("Submit"));
		search.click();
	}
	
	@AfterSuite
	public void CloseApplication()
	{
		driver.close();
	}

}

